/*      */ package org.apache.http.impl.auth;
/*      */ 
/*      */ import java.io.UnsupportedEncodingException;
/*      */ import java.nio.charset.Charset;
/*      */ import java.security.Key;
/*      */ import java.security.MessageDigest;
/*      */ import java.security.SecureRandom;
/*      */ import java.util.Arrays;
/*      */ import java.util.Locale;
/*      */ import javax.crypto.Cipher;
/*      */ import javax.crypto.spec.SecretKeySpec;
/*      */ import org.apache.commons.codec.binary.Base64;
/*      */ import org.apache.http.Consts;
/*      */ import org.apache.http.util.CharsetUtils;
/*      */ import org.apache.http.util.EncodingUtils;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ final class NTLMEngineImpl
/*      */   implements NTLMEngine
/*      */ {
/*   53 */   private static final Charset UNICODE_LITTLE_UNMARKED = CharsetUtils.lookup("UnicodeLittleUnmarked");
/*      */   
/*   55 */   private static final Charset DEFAULT_CHARSET = Consts.ASCII;
/*      */   
/*      */   protected static final int FLAG_REQUEST_UNICODE_ENCODING = 1;
/*      */   
/*      */   protected static final int FLAG_REQUEST_TARGET = 4;
/*      */   
/*      */   protected static final int FLAG_REQUEST_SIGN = 16;
/*      */   
/*      */   protected static final int FLAG_REQUEST_SEAL = 32;
/*      */   
/*      */   protected static final int FLAG_REQUEST_LAN_MANAGER_KEY = 128;
/*      */   
/*      */   protected static final int FLAG_REQUEST_NTLMv1 = 512;
/*      */   protected static final int FLAG_DOMAIN_PRESENT = 4096;
/*      */   protected static final int FLAG_WORKSTATION_PRESENT = 8192;
/*      */   protected static final int FLAG_REQUEST_ALWAYS_SIGN = 32768;
/*      */   protected static final int FLAG_REQUEST_NTLM2_SESSION = 524288;
/*      */   protected static final int FLAG_REQUEST_VERSION = 33554432;
/*      */   protected static final int FLAG_TARGETINFO_PRESENT = 8388608;
/*      */   protected static final int FLAG_REQUEST_128BIT_KEY_EXCH = 536870912;
/*      */   protected static final int FLAG_REQUEST_EXPLICIT_KEY_EXCH = 1073741824;
/*      */   protected static final int FLAG_REQUEST_56BIT_ENCRYPTION = -2147483648;
/*      */   private static final SecureRandom RND_GEN;
/*      */   private static final byte[] SIGNATURE;
/*      */   
/*      */   static {
/*   81 */     SecureRandom rnd = null;
/*      */     try {
/*   83 */       rnd = SecureRandom.getInstance("SHA1PRNG");
/*   84 */     } catch (Exception ignore) {}
/*      */     
/*   86 */     RND_GEN = rnd;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*   93 */     byte[] bytesWithoutNull = "NTLMSSP".getBytes(Consts.ASCII);
/*   94 */     SIGNATURE = new byte[bytesWithoutNull.length + 1];
/*   95 */     System.arraycopy(bytesWithoutNull, 0, SIGNATURE, 0, bytesWithoutNull.length);
/*   96 */     SIGNATURE[bytesWithoutNull.length] = 0;
/*      */   }
/*      */   
/*   99 */   private static final String TYPE_1_MESSAGE = (new Type1Message()).getResponse();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static String getResponseFor(String message, String username, String password, String host, String domain) throws NTLMEngineException {
/*      */     String response;
/*  122 */     if (message == null || message.trim().equals("")) {
/*  123 */       response = getType1Message(host, domain);
/*      */     } else {
/*  125 */       Type2Message t2m = new Type2Message(message);
/*  126 */       response = getType3Message(username, password, host, domain, t2m.getChallenge(), t2m.getFlags(), t2m.getTarget(), t2m.getTargetInfo());
/*      */     } 
/*      */     
/*  129 */     return response;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static String getType1Message(String host, String domain) throws NTLMEngineException {
/*  146 */     return TYPE_1_MESSAGE;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static String getType3Message(String user, String password, String host, String domain, byte[] nonce, int type2Flags, String target, byte[] targetInformation) throws NTLMEngineException {
/*  172 */     return (new Type3Message(domain, host, user, password, nonce, type2Flags, target, targetInformation)).getResponse();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static String stripDotSuffix(String value) {
/*  178 */     if (value == null) {
/*  179 */       return null;
/*      */     }
/*  181 */     int index = value.indexOf(".");
/*  182 */     if (index != -1) {
/*  183 */       return value.substring(0, index);
/*      */     }
/*  185 */     return value;
/*      */   }
/*      */ 
/*      */   
/*      */   private static String convertHost(String host) {
/*  190 */     return stripDotSuffix(host);
/*      */   }
/*      */ 
/*      */   
/*      */   private static String convertDomain(String domain) {
/*  195 */     return stripDotSuffix(domain);
/*      */   }
/*      */   
/*      */   private static int readULong(byte[] src, int index) throws NTLMEngineException {
/*  199 */     if (src.length < index + 4) {
/*  200 */       throw new NTLMEngineException("NTLM authentication - buffer too small for DWORD");
/*      */     }
/*  202 */     return src[index] & 0xFF | (src[index + 1] & 0xFF) << 8 | (src[index + 2] & 0xFF) << 16 | (src[index + 3] & 0xFF) << 24;
/*      */   }
/*      */ 
/*      */   
/*      */   private static int readUShort(byte[] src, int index) throws NTLMEngineException {
/*  207 */     if (src.length < index + 2) {
/*  208 */       throw new NTLMEngineException("NTLM authentication - buffer too small for WORD");
/*      */     }
/*  210 */     return src[index] & 0xFF | (src[index + 1] & 0xFF) << 8;
/*      */   }
/*      */   
/*      */   private static byte[] readSecurityBuffer(byte[] src, int index) throws NTLMEngineException {
/*  214 */     int length = readUShort(src, index);
/*  215 */     int offset = readULong(src, index + 4);
/*  216 */     if (src.length < offset + length) {
/*  217 */       throw new NTLMEngineException("NTLM authentication - buffer too small for data item");
/*      */     }
/*      */     
/*  220 */     byte[] buffer = new byte[length];
/*  221 */     System.arraycopy(src, offset, buffer, 0, length);
/*  222 */     return buffer;
/*      */   }
/*      */ 
/*      */   
/*      */   private static byte[] makeRandomChallenge() throws NTLMEngineException {
/*  227 */     if (RND_GEN == null) {
/*  228 */       throw new NTLMEngineException("Random generator not available");
/*      */     }
/*  230 */     byte[] rval = new byte[8];
/*  231 */     synchronized (RND_GEN) {
/*  232 */       RND_GEN.nextBytes(rval);
/*      */     } 
/*  234 */     return rval;
/*      */   }
/*      */ 
/*      */   
/*      */   private static byte[] makeSecondaryKey() throws NTLMEngineException {
/*  239 */     if (RND_GEN == null) {
/*  240 */       throw new NTLMEngineException("Random generator not available");
/*      */     }
/*  242 */     byte[] rval = new byte[16];
/*  243 */     synchronized (RND_GEN) {
/*  244 */       RND_GEN.nextBytes(rval);
/*      */     } 
/*  246 */     return rval;
/*      */   }
/*      */ 
/*      */   
/*      */   protected static class CipherGen
/*      */   {
/*      */     protected final String domain;
/*      */     
/*      */     protected final String user;
/*      */     
/*      */     protected final String password;
/*      */     
/*      */     protected final byte[] challenge;
/*      */     protected final String target;
/*      */     protected final byte[] targetInformation;
/*      */     protected byte[] clientChallenge;
/*      */     protected byte[] clientChallenge2;
/*      */     protected byte[] secondaryKey;
/*      */     protected byte[] timestamp;
/*  265 */     protected byte[] lmHash = null;
/*  266 */     protected byte[] lmResponse = null;
/*  267 */     protected byte[] ntlmHash = null;
/*  268 */     protected byte[] ntlmResponse = null;
/*  269 */     protected byte[] ntlmv2Hash = null;
/*  270 */     protected byte[] lmv2Hash = null;
/*  271 */     protected byte[] lmv2Response = null;
/*  272 */     protected byte[] ntlmv2Blob = null;
/*  273 */     protected byte[] ntlmv2Response = null;
/*  274 */     protected byte[] ntlm2SessionResponse = null;
/*  275 */     protected byte[] lm2SessionResponse = null;
/*  276 */     protected byte[] lmUserSessionKey = null;
/*  277 */     protected byte[] ntlmUserSessionKey = null;
/*  278 */     protected byte[] ntlmv2UserSessionKey = null;
/*  279 */     protected byte[] ntlm2SessionResponseUserSessionKey = null;
/*  280 */     protected byte[] lanManagerSessionKey = null;
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public CipherGen(String domain, String user, String password, byte[] challenge, String target, byte[] targetInformation, byte[] clientChallenge, byte[] clientChallenge2, byte[] secondaryKey, byte[] timestamp) {
/*  286 */       this.domain = domain;
/*  287 */       this.target = target;
/*  288 */       this.user = user;
/*  289 */       this.password = password;
/*  290 */       this.challenge = challenge;
/*  291 */       this.targetInformation = targetInformation;
/*  292 */       this.clientChallenge = clientChallenge;
/*  293 */       this.clientChallenge2 = clientChallenge2;
/*  294 */       this.secondaryKey = secondaryKey;
/*  295 */       this.timestamp = timestamp;
/*      */     }
/*      */ 
/*      */     
/*      */     public CipherGen(String domain, String user, String password, byte[] challenge, String target, byte[] targetInformation) {
/*  300 */       this(domain, user, password, challenge, target, targetInformation, null, null, null, null);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getClientChallenge() throws NTLMEngineException {
/*  306 */       if (this.clientChallenge == null) {
/*  307 */         this.clientChallenge = NTLMEngineImpl.makeRandomChallenge();
/*      */       }
/*  309 */       return this.clientChallenge;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getClientChallenge2() throws NTLMEngineException {
/*  315 */       if (this.clientChallenge2 == null) {
/*  316 */         this.clientChallenge2 = NTLMEngineImpl.makeRandomChallenge();
/*      */       }
/*  318 */       return this.clientChallenge2;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getSecondaryKey() throws NTLMEngineException {
/*  324 */       if (this.secondaryKey == null) {
/*  325 */         this.secondaryKey = NTLMEngineImpl.makeSecondaryKey();
/*      */       }
/*  327 */       return this.secondaryKey;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getLMHash() throws NTLMEngineException {
/*  333 */       if (this.lmHash == null) {
/*  334 */         this.lmHash = NTLMEngineImpl.lmHash(this.password);
/*      */       }
/*  336 */       return this.lmHash;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getLMResponse() throws NTLMEngineException {
/*  342 */       if (this.lmResponse == null) {
/*  343 */         this.lmResponse = NTLMEngineImpl.lmResponse(getLMHash(), this.challenge);
/*      */       }
/*  345 */       return this.lmResponse;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getNTLMHash() throws NTLMEngineException {
/*  351 */       if (this.ntlmHash == null) {
/*  352 */         this.ntlmHash = NTLMEngineImpl.ntlmHash(this.password);
/*      */       }
/*  354 */       return this.ntlmHash;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getNTLMResponse() throws NTLMEngineException {
/*  360 */       if (this.ntlmResponse == null) {
/*  361 */         this.ntlmResponse = NTLMEngineImpl.lmResponse(getNTLMHash(), this.challenge);
/*      */       }
/*  363 */       return this.ntlmResponse;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getLMv2Hash() throws NTLMEngineException {
/*  369 */       if (this.lmv2Hash == null) {
/*  370 */         this.lmv2Hash = NTLMEngineImpl.lmv2Hash(this.domain, this.user, getNTLMHash());
/*      */       }
/*  372 */       return this.lmv2Hash;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getNTLMv2Hash() throws NTLMEngineException {
/*  378 */       if (this.ntlmv2Hash == null) {
/*  379 */         this.ntlmv2Hash = NTLMEngineImpl.ntlmv2Hash(this.domain, this.user, getNTLMHash());
/*      */       }
/*  381 */       return this.ntlmv2Hash;
/*      */     }
/*      */ 
/*      */     
/*      */     public byte[] getTimestamp() {
/*  386 */       if (this.timestamp == null) {
/*  387 */         long time = System.currentTimeMillis();
/*  388 */         time += 11644473600000L;
/*  389 */         time *= 10000L;
/*      */         
/*  391 */         this.timestamp = new byte[8];
/*  392 */         for (int i = 0; i < 8; i++) {
/*  393 */           this.timestamp[i] = (byte)(int)time;
/*  394 */           time >>>= 8L;
/*      */         } 
/*      */       } 
/*  397 */       return this.timestamp;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getNTLMv2Blob() throws NTLMEngineException {
/*  403 */       if (this.ntlmv2Blob == null) {
/*  404 */         this.ntlmv2Blob = NTLMEngineImpl.createBlob(getClientChallenge2(), this.targetInformation, getTimestamp());
/*      */       }
/*  406 */       return this.ntlmv2Blob;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getNTLMv2Response() throws NTLMEngineException {
/*  412 */       if (this.ntlmv2Response == null) {
/*  413 */         this.ntlmv2Response = NTLMEngineImpl.lmv2Response(getNTLMv2Hash(), this.challenge, getNTLMv2Blob());
/*      */       }
/*  415 */       return this.ntlmv2Response;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getLMv2Response() throws NTLMEngineException {
/*  421 */       if (this.lmv2Response == null) {
/*  422 */         this.lmv2Response = NTLMEngineImpl.lmv2Response(getLMv2Hash(), this.challenge, getClientChallenge());
/*      */       }
/*  424 */       return this.lmv2Response;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getNTLM2SessionResponse() throws NTLMEngineException {
/*  430 */       if (this.ntlm2SessionResponse == null) {
/*  431 */         this.ntlm2SessionResponse = NTLMEngineImpl.ntlm2SessionResponse(getNTLMHash(), this.challenge, getClientChallenge());
/*      */       }
/*  433 */       return this.ntlm2SessionResponse;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getLM2SessionResponse() throws NTLMEngineException {
/*  439 */       if (this.lm2SessionResponse == null) {
/*  440 */         byte[] clntChallenge = getClientChallenge();
/*  441 */         this.lm2SessionResponse = new byte[24];
/*  442 */         System.arraycopy(clntChallenge, 0, this.lm2SessionResponse, 0, clntChallenge.length);
/*  443 */         Arrays.fill(this.lm2SessionResponse, clntChallenge.length, this.lm2SessionResponse.length, (byte)0);
/*      */       } 
/*  445 */       return this.lm2SessionResponse;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getLMUserSessionKey() throws NTLMEngineException {
/*  451 */       if (this.lmUserSessionKey == null) {
/*  452 */         this.lmUserSessionKey = new byte[16];
/*  453 */         System.arraycopy(getLMHash(), 0, this.lmUserSessionKey, 0, 8);
/*  454 */         Arrays.fill(this.lmUserSessionKey, 8, 16, (byte)0);
/*      */       } 
/*  456 */       return this.lmUserSessionKey;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getNTLMUserSessionKey() throws NTLMEngineException {
/*  462 */       if (this.ntlmUserSessionKey == null) {
/*  463 */         NTLMEngineImpl.MD4 md4 = new NTLMEngineImpl.MD4();
/*  464 */         md4.update(getNTLMHash());
/*  465 */         this.ntlmUserSessionKey = md4.getOutput();
/*      */       } 
/*  467 */       return this.ntlmUserSessionKey;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getNTLMv2UserSessionKey() throws NTLMEngineException {
/*  473 */       if (this.ntlmv2UserSessionKey == null) {
/*  474 */         byte[] ntlmv2hash = getNTLMv2Hash();
/*  475 */         byte[] truncatedResponse = new byte[16];
/*  476 */         System.arraycopy(getNTLMv2Response(), 0, truncatedResponse, 0, 16);
/*  477 */         this.ntlmv2UserSessionKey = NTLMEngineImpl.hmacMD5(truncatedResponse, ntlmv2hash);
/*      */       } 
/*  479 */       return this.ntlmv2UserSessionKey;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getNTLM2SessionResponseUserSessionKey() throws NTLMEngineException {
/*  485 */       if (this.ntlm2SessionResponseUserSessionKey == null) {
/*  486 */         byte[] ntlm2SessionResponseNonce = getLM2SessionResponse();
/*  487 */         byte[] sessionNonce = new byte[this.challenge.length + ntlm2SessionResponseNonce.length];
/*  488 */         System.arraycopy(this.challenge, 0, sessionNonce, 0, this.challenge.length);
/*  489 */         System.arraycopy(ntlm2SessionResponseNonce, 0, sessionNonce, this.challenge.length, ntlm2SessionResponseNonce.length);
/*  490 */         this.ntlm2SessionResponseUserSessionKey = NTLMEngineImpl.hmacMD5(sessionNonce, getNTLMUserSessionKey());
/*      */       } 
/*  492 */       return this.ntlm2SessionResponseUserSessionKey;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public byte[] getLanManagerSessionKey() throws NTLMEngineException {
/*  498 */       if (this.lanManagerSessionKey == null) {
/*      */         try {
/*  500 */           byte[] keyBytes = new byte[14];
/*  501 */           System.arraycopy(getLMHash(), 0, keyBytes, 0, 8);
/*  502 */           Arrays.fill(keyBytes, 8, keyBytes.length, (byte)-67);
/*  503 */           Key lowKey = NTLMEngineImpl.createDESKey(keyBytes, 0);
/*  504 */           Key highKey = NTLMEngineImpl.createDESKey(keyBytes, 7);
/*  505 */           byte[] truncatedResponse = new byte[8];
/*  506 */           System.arraycopy(getLMResponse(), 0, truncatedResponse, 0, truncatedResponse.length);
/*  507 */           Cipher des = Cipher.getInstance("DES/ECB/NoPadding");
/*  508 */           des.init(1, lowKey);
/*  509 */           byte[] lowPart = des.doFinal(truncatedResponse);
/*  510 */           des = Cipher.getInstance("DES/ECB/NoPadding");
/*  511 */           des.init(1, highKey);
/*  512 */           byte[] highPart = des.doFinal(truncatedResponse);
/*  513 */           this.lanManagerSessionKey = new byte[16];
/*  514 */           System.arraycopy(lowPart, 0, this.lanManagerSessionKey, 0, lowPart.length);
/*  515 */           System.arraycopy(highPart, 0, this.lanManagerSessionKey, lowPart.length, highPart.length);
/*  516 */         } catch (Exception e) {
/*  517 */           throw new NTLMEngineException(e.getMessage(), e);
/*      */         } 
/*      */       }
/*  520 */       return this.lanManagerSessionKey;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static byte[] hmacMD5(byte[] value, byte[] key) throws NTLMEngineException {
/*  527 */     HMACMD5 hmacMD5 = new HMACMD5(key);
/*  528 */     hmacMD5.update(value);
/*  529 */     return hmacMD5.getOutput();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static byte[] RC4(byte[] value, byte[] key) throws NTLMEngineException {
/*      */     try {
/*  536 */       Cipher rc4 = Cipher.getInstance("RC4");
/*  537 */       rc4.init(1, new SecretKeySpec(key, "RC4"));
/*  538 */       return rc4.doFinal(value);
/*  539 */     } catch (Exception e) {
/*  540 */       throw new NTLMEngineException(e.getMessage(), e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static byte[] ntlm2SessionResponse(byte[] ntlmHash, byte[] challenge, byte[] clientChallenge) throws NTLMEngineException {
/*      */     try {
/*  555 */       MessageDigest md5 = MessageDigest.getInstance("MD5");
/*  556 */       md5.update(challenge);
/*  557 */       md5.update(clientChallenge);
/*  558 */       byte[] digest = md5.digest();
/*      */       
/*  560 */       byte[] sessionHash = new byte[8];
/*  561 */       System.arraycopy(digest, 0, sessionHash, 0, 8);
/*  562 */       return lmResponse(ntlmHash, sessionHash);
/*  563 */     } catch (Exception e) {
/*  564 */       if (e instanceof NTLMEngineException) {
/*  565 */         throw (NTLMEngineException)e;
/*      */       }
/*  567 */       throw new NTLMEngineException(e.getMessage(), e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static byte[] lmHash(String password) throws NTLMEngineException {
/*      */     try {
/*  582 */       byte[] oemPassword = password.toUpperCase(Locale.ROOT).getBytes(Consts.ASCII);
/*  583 */       int length = Math.min(oemPassword.length, 14);
/*  584 */       byte[] keyBytes = new byte[14];
/*  585 */       System.arraycopy(oemPassword, 0, keyBytes, 0, length);
/*  586 */       Key lowKey = createDESKey(keyBytes, 0);
/*  587 */       Key highKey = createDESKey(keyBytes, 7);
/*  588 */       byte[] magicConstant = "KGS!@#$%".getBytes(Consts.ASCII);
/*  589 */       Cipher des = Cipher.getInstance("DES/ECB/NoPadding");
/*  590 */       des.init(1, lowKey);
/*  591 */       byte[] lowHash = des.doFinal(magicConstant);
/*  592 */       des.init(1, highKey);
/*  593 */       byte[] highHash = des.doFinal(magicConstant);
/*  594 */       byte[] lmHash = new byte[16];
/*  595 */       System.arraycopy(lowHash, 0, lmHash, 0, 8);
/*  596 */       System.arraycopy(highHash, 0, lmHash, 8, 8);
/*  597 */       return lmHash;
/*  598 */     } catch (Exception e) {
/*  599 */       throw new NTLMEngineException(e.getMessage(), e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static byte[] ntlmHash(String password) throws NTLMEngineException {
/*  613 */     if (UNICODE_LITTLE_UNMARKED == null) {
/*  614 */       throw new NTLMEngineException("Unicode not supported");
/*      */     }
/*  616 */     byte[] unicodePassword = password.getBytes(UNICODE_LITTLE_UNMARKED);
/*  617 */     MD4 md4 = new MD4();
/*  618 */     md4.update(unicodePassword);
/*  619 */     return md4.getOutput();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static byte[] lmv2Hash(String domain, String user, byte[] ntlmHash) throws NTLMEngineException {
/*  630 */     if (UNICODE_LITTLE_UNMARKED == null) {
/*  631 */       throw new NTLMEngineException("Unicode not supported");
/*      */     }
/*  633 */     HMACMD5 hmacMD5 = new HMACMD5(ntlmHash);
/*      */     
/*  635 */     hmacMD5.update(user.toUpperCase(Locale.ROOT).getBytes(UNICODE_LITTLE_UNMARKED));
/*  636 */     if (domain != null) {
/*  637 */       hmacMD5.update(domain.toUpperCase(Locale.ROOT).getBytes(UNICODE_LITTLE_UNMARKED));
/*      */     }
/*  639 */     return hmacMD5.getOutput();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static byte[] ntlmv2Hash(String domain, String user, byte[] ntlmHash) throws NTLMEngineException {
/*  650 */     if (UNICODE_LITTLE_UNMARKED == null) {
/*  651 */       throw new NTLMEngineException("Unicode not supported");
/*      */     }
/*  653 */     HMACMD5 hmacMD5 = new HMACMD5(ntlmHash);
/*      */     
/*  655 */     hmacMD5.update(user.toUpperCase(Locale.ROOT).getBytes(UNICODE_LITTLE_UNMARKED));
/*  656 */     if (domain != null) {
/*  657 */       hmacMD5.update(domain.getBytes(UNICODE_LITTLE_UNMARKED));
/*      */     }
/*  659 */     return hmacMD5.getOutput();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static byte[] lmResponse(byte[] hash, byte[] challenge) throws NTLMEngineException {
/*      */     try {
/*  674 */       byte[] keyBytes = new byte[21];
/*  675 */       System.arraycopy(hash, 0, keyBytes, 0, 16);
/*  676 */       Key lowKey = createDESKey(keyBytes, 0);
/*  677 */       Key middleKey = createDESKey(keyBytes, 7);
/*  678 */       Key highKey = createDESKey(keyBytes, 14);
/*  679 */       Cipher des = Cipher.getInstance("DES/ECB/NoPadding");
/*  680 */       des.init(1, lowKey);
/*  681 */       byte[] lowResponse = des.doFinal(challenge);
/*  682 */       des.init(1, middleKey);
/*  683 */       byte[] middleResponse = des.doFinal(challenge);
/*  684 */       des.init(1, highKey);
/*  685 */       byte[] highResponse = des.doFinal(challenge);
/*  686 */       byte[] lmResponse = new byte[24];
/*  687 */       System.arraycopy(lowResponse, 0, lmResponse, 0, 8);
/*  688 */       System.arraycopy(middleResponse, 0, lmResponse, 8, 8);
/*  689 */       System.arraycopy(highResponse, 0, lmResponse, 16, 8);
/*  690 */       return lmResponse;
/*  691 */     } catch (Exception e) {
/*  692 */       throw new NTLMEngineException(e.getMessage(), e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static byte[] lmv2Response(byte[] hash, byte[] challenge, byte[] clientData) throws NTLMEngineException {
/*  712 */     HMACMD5 hmacMD5 = new HMACMD5(hash);
/*  713 */     hmacMD5.update(challenge);
/*  714 */     hmacMD5.update(clientData);
/*  715 */     byte[] mac = hmacMD5.getOutput();
/*  716 */     byte[] lmv2Response = new byte[mac.length + clientData.length];
/*  717 */     System.arraycopy(mac, 0, lmv2Response, 0, mac.length);
/*  718 */     System.arraycopy(clientData, 0, lmv2Response, mac.length, clientData.length);
/*  719 */     return lmv2Response;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static byte[] createBlob(byte[] clientChallenge, byte[] targetInformation, byte[] timestamp) {
/*  734 */     byte[] blobSignature = { 1, 1, 0, 0 };
/*  735 */     byte[] reserved = { 0, 0, 0, 0 };
/*  736 */     byte[] unknown1 = { 0, 0, 0, 0 };
/*  737 */     byte[] unknown2 = { 0, 0, 0, 0 };
/*  738 */     byte[] blob = new byte[blobSignature.length + reserved.length + timestamp.length + 8 + unknown1.length + targetInformation.length + unknown2.length];
/*      */     
/*  740 */     int offset = 0;
/*  741 */     System.arraycopy(blobSignature, 0, blob, offset, blobSignature.length);
/*  742 */     offset += blobSignature.length;
/*  743 */     System.arraycopy(reserved, 0, blob, offset, reserved.length);
/*  744 */     offset += reserved.length;
/*  745 */     System.arraycopy(timestamp, 0, blob, offset, timestamp.length);
/*  746 */     offset += timestamp.length;
/*  747 */     System.arraycopy(clientChallenge, 0, blob, offset, 8);
/*  748 */     offset += 8;
/*  749 */     System.arraycopy(unknown1, 0, blob, offset, unknown1.length);
/*  750 */     offset += unknown1.length;
/*  751 */     System.arraycopy(targetInformation, 0, blob, offset, targetInformation.length);
/*  752 */     offset += targetInformation.length;
/*  753 */     System.arraycopy(unknown2, 0, blob, offset, unknown2.length);
/*  754 */     offset += unknown2.length;
/*  755 */     return blob;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static Key createDESKey(byte[] bytes, int offset) {
/*  771 */     byte[] keyBytes = new byte[7];
/*  772 */     System.arraycopy(bytes, offset, keyBytes, 0, 7);
/*  773 */     byte[] material = new byte[8];
/*  774 */     material[0] = keyBytes[0];
/*  775 */     material[1] = (byte)(keyBytes[0] << 7 | (keyBytes[1] & 0xFF) >>> 1);
/*  776 */     material[2] = (byte)(keyBytes[1] << 6 | (keyBytes[2] & 0xFF) >>> 2);
/*  777 */     material[3] = (byte)(keyBytes[2] << 5 | (keyBytes[3] & 0xFF) >>> 3);
/*  778 */     material[4] = (byte)(keyBytes[3] << 4 | (keyBytes[4] & 0xFF) >>> 4);
/*  779 */     material[5] = (byte)(keyBytes[4] << 3 | (keyBytes[5] & 0xFF) >>> 5);
/*  780 */     material[6] = (byte)(keyBytes[5] << 2 | (keyBytes[6] & 0xFF) >>> 6);
/*  781 */     material[7] = (byte)(keyBytes[6] << 1);
/*  782 */     oddParity(material);
/*  783 */     return new SecretKeySpec(material, "DES");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static void oddParity(byte[] bytes) {
/*  793 */     for (int i = 0; i < bytes.length; i++) {
/*  794 */       byte b = bytes[i];
/*  795 */       boolean needsParity = (((b >>> 7 ^ b >>> 6 ^ b >>> 5 ^ b >>> 4 ^ b >>> 3 ^ b >>> 2 ^ b >>> 1) & 0x1) == 0);
/*      */       
/*  797 */       if (needsParity) {
/*  798 */         bytes[i] = (byte)(bytes[i] | 0x1);
/*      */       } else {
/*  800 */         bytes[i] = (byte)(bytes[i] & 0xFFFFFFFE);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   static class NTLMMessage
/*      */   {
/*  808 */     private byte[] messageContents = null;
/*      */ 
/*      */     
/*  811 */     private int currentOutputPosition = 0;
/*      */ 
/*      */ 
/*      */     
/*      */     NTLMMessage() {}
/*      */ 
/*      */     
/*      */     NTLMMessage(String messageBody, int expectedType) throws NTLMEngineException {
/*  819 */       this.messageContents = Base64.decodeBase64(messageBody.getBytes(NTLMEngineImpl.DEFAULT_CHARSET));
/*      */       
/*  821 */       if (this.messageContents.length < NTLMEngineImpl.SIGNATURE.length) {
/*  822 */         throw new NTLMEngineException("NTLM message decoding error - packet too short");
/*      */       }
/*  824 */       int i = 0;
/*  825 */       while (i < NTLMEngineImpl.SIGNATURE.length) {
/*  826 */         if (this.messageContents[i] != NTLMEngineImpl.SIGNATURE[i]) {
/*  827 */           throw new NTLMEngineException("NTLM message expected - instead got unrecognized bytes");
/*      */         }
/*      */         
/*  830 */         i++;
/*      */       } 
/*      */ 
/*      */       
/*  834 */       int type = readULong(NTLMEngineImpl.SIGNATURE.length);
/*  835 */       if (type != expectedType) {
/*  836 */         throw new NTLMEngineException("NTLM type " + Integer.toString(expectedType) + " message expected - instead got type " + Integer.toString(type));
/*      */       }
/*      */ 
/*      */       
/*  840 */       this.currentOutputPosition = this.messageContents.length;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected int getPreambleLength() {
/*  848 */       return NTLMEngineImpl.SIGNATURE.length + 4;
/*      */     }
/*      */ 
/*      */     
/*      */     protected int getMessageLength() {
/*  853 */       return this.currentOutputPosition;
/*      */     }
/*      */ 
/*      */     
/*      */     protected byte readByte(int position) throws NTLMEngineException {
/*  858 */       if (this.messageContents.length < position + 1) {
/*  859 */         throw new NTLMEngineException("NTLM: Message too short");
/*      */       }
/*  861 */       return this.messageContents[position];
/*      */     }
/*      */ 
/*      */     
/*      */     protected void readBytes(byte[] buffer, int position) throws NTLMEngineException {
/*  866 */       if (this.messageContents.length < position + buffer.length) {
/*  867 */         throw new NTLMEngineException("NTLM: Message too short");
/*      */       }
/*  869 */       System.arraycopy(this.messageContents, position, buffer, 0, buffer.length);
/*      */     }
/*      */ 
/*      */     
/*      */     protected int readUShort(int position) throws NTLMEngineException {
/*  874 */       return NTLMEngineImpl.readUShort(this.messageContents, position);
/*      */     }
/*      */ 
/*      */     
/*      */     protected int readULong(int position) throws NTLMEngineException {
/*  879 */       return NTLMEngineImpl.readULong(this.messageContents, position);
/*      */     }
/*      */ 
/*      */     
/*      */     protected byte[] readSecurityBuffer(int position) throws NTLMEngineException {
/*  884 */       return NTLMEngineImpl.readSecurityBuffer(this.messageContents, position);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected void prepareResponse(int maxlength, int messageType) {
/*  896 */       this.messageContents = new byte[maxlength];
/*  897 */       this.currentOutputPosition = 0;
/*  898 */       addBytes(NTLMEngineImpl.SIGNATURE);
/*  899 */       addULong(messageType);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected void addByte(byte b) {
/*  909 */       this.messageContents[this.currentOutputPosition] = b;
/*  910 */       this.currentOutputPosition++;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     protected void addBytes(byte[] bytes) {
/*  920 */       if (bytes == null) {
/*      */         return;
/*      */       }
/*  923 */       for (byte b : bytes) {
/*  924 */         this.messageContents[this.currentOutputPosition] = b;
/*  925 */         this.currentOutputPosition++;
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     protected void addUShort(int value) {
/*  931 */       addByte((byte)(value & 0xFF));
/*  932 */       addByte((byte)(value >> 8 & 0xFF));
/*      */     }
/*      */ 
/*      */     
/*      */     protected void addULong(int value) {
/*  937 */       addByte((byte)(value & 0xFF));
/*  938 */       addByte((byte)(value >> 8 & 0xFF));
/*  939 */       addByte((byte)(value >> 16 & 0xFF));
/*  940 */       addByte((byte)(value >> 24 & 0xFF));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     String getResponse() {
/*      */       byte[] resp;
/*  951 */       if (this.messageContents.length > this.currentOutputPosition) {
/*  952 */         byte[] tmp = new byte[this.currentOutputPosition];
/*  953 */         System.arraycopy(this.messageContents, 0, tmp, 0, this.currentOutputPosition);
/*  954 */         resp = tmp;
/*      */       } else {
/*  956 */         resp = this.messageContents;
/*      */       } 
/*  958 */       return EncodingUtils.getAsciiString(Base64.encodeBase64(resp));
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static class Type1Message
/*      */     extends NTLMMessage
/*      */   {
/*      */     private final byte[] hostBytes;
/*      */     
/*      */     private final byte[] domainBytes;
/*      */     
/*      */     Type1Message(String domain, String host) throws NTLMEngineException {
/*  971 */       if (NTLMEngineImpl.UNICODE_LITTLE_UNMARKED == null) {
/*  972 */         throw new NTLMEngineException("Unicode not supported");
/*      */       }
/*      */       
/*  975 */       String unqualifiedHost = NTLMEngineImpl.convertHost(host);
/*      */       
/*  977 */       String unqualifiedDomain = NTLMEngineImpl.convertDomain(domain);
/*      */       
/*  979 */       this.hostBytes = (unqualifiedHost != null) ? unqualifiedHost.getBytes(NTLMEngineImpl.UNICODE_LITTLE_UNMARKED) : null;
/*      */       
/*  981 */       this.domainBytes = (unqualifiedDomain != null) ? unqualifiedDomain.toUpperCase(Locale.ROOT).getBytes(NTLMEngineImpl.UNICODE_LITTLE_UNMARKED) : null;
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     Type1Message() {
/*  987 */       this.hostBytes = null;
/*  988 */       this.domainBytes = null;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     String getResponse() {
/*  998 */       int finalLength = 40;
/*      */ 
/*      */ 
/*      */       
/* 1002 */       prepareResponse(40, 1);
/*      */ 
/*      */       
/* 1005 */       addULong(-1576500735);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1030 */       addUShort(0);
/* 1031 */       addUShort(0);
/*      */ 
/*      */       
/* 1034 */       addULong(40);
/*      */ 
/*      */       
/* 1037 */       addUShort(0);
/* 1038 */       addUShort(0);
/*      */ 
/*      */       
/* 1041 */       addULong(40);
/*      */ 
/*      */       
/* 1044 */       addUShort(261);
/*      */       
/* 1046 */       addULong(2600);
/*      */       
/* 1048 */       addUShort(3840);
/*      */ 
/*      */       
/* 1051 */       if (this.hostBytes != null) {
/* 1052 */         addBytes(this.hostBytes);
/*      */       }
/*      */       
/* 1055 */       if (this.domainBytes != null) {
/* 1056 */         addBytes(this.domainBytes);
/*      */       }
/*      */       
/* 1059 */       return super.getResponse();
/*      */     }
/*      */   }
/*      */   
/*      */   static class Type2Message
/*      */     extends NTLMMessage
/*      */   {
/*      */     protected byte[] challenge;
/*      */     protected String target;
/*      */     protected byte[] targetInfo;
/*      */     protected int flags;
/*      */     
/*      */     Type2Message(String message) throws NTLMEngineException {
/* 1072 */       super(message, 2);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1089 */       this.challenge = new byte[8];
/* 1090 */       readBytes(this.challenge, 24);
/*      */       
/* 1092 */       this.flags = readULong(20);
/*      */       
/* 1094 */       if ((this.flags & 0x1) == 0) {
/* 1095 */         throw new NTLMEngineException("NTLM type 2 message indicates no support for Unicode. Flags are: " + Integer.toString(this.flags));
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1101 */       this.target = null;
/*      */ 
/*      */ 
/*      */       
/* 1105 */       if (getMessageLength() >= 20) {
/* 1106 */         byte[] bytes = readSecurityBuffer(12);
/* 1107 */         if (bytes.length != 0) {
/*      */           try {
/* 1109 */             this.target = new String(bytes, "UnicodeLittleUnmarked");
/* 1110 */           } catch (UnsupportedEncodingException e) {
/* 1111 */             throw new NTLMEngineException(e.getMessage(), e);
/*      */           } 
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/* 1117 */       this.targetInfo = null;
/*      */       
/* 1119 */       if (getMessageLength() >= 48) {
/* 1120 */         byte[] bytes = readSecurityBuffer(40);
/* 1121 */         if (bytes.length != 0) {
/* 1122 */           this.targetInfo = bytes;
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     byte[] getChallenge() {
/* 1129 */       return this.challenge;
/*      */     }
/*      */ 
/*      */     
/*      */     String getTarget() {
/* 1134 */       return this.target;
/*      */     }
/*      */ 
/*      */     
/*      */     byte[] getTargetInfo() {
/* 1139 */       return this.targetInfo;
/*      */     }
/*      */ 
/*      */     
/*      */     int getFlags() {
/* 1144 */       return this.flags;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   static class Type3Message
/*      */     extends NTLMMessage
/*      */   {
/*      */     protected int type2Flags;
/*      */     
/*      */     protected byte[] domainBytes;
/*      */     
/*      */     protected byte[] hostBytes;
/*      */     
/*      */     protected byte[] userBytes;
/*      */     
/*      */     protected byte[] lmResp;
/*      */     
/*      */     protected byte[] ntResp;
/*      */     
/*      */     protected byte[] sessionKey;
/*      */     
/*      */     Type3Message(String domain, String host, String user, String password, byte[] nonce, int type2Flags, String target, byte[] targetInformation) throws NTLMEngineException {
/*      */       byte[] userSessionKey;
/* 1168 */       this.type2Flags = type2Flags;
/*      */ 
/*      */       
/* 1171 */       String unqualifiedHost = NTLMEngineImpl.convertHost(host);
/*      */       
/* 1173 */       String unqualifiedDomain = NTLMEngineImpl.convertDomain(domain);
/*      */ 
/*      */       
/* 1176 */       NTLMEngineImpl.CipherGen gen = new NTLMEngineImpl.CipherGen(unqualifiedDomain, user, password, nonce, target, targetInformation);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/* 1184 */         if ((type2Flags & 0x800000) != 0 && targetInformation != null && target != null) {
/*      */ 
/*      */           
/* 1187 */           this.ntResp = gen.getNTLMv2Response();
/* 1188 */           this.lmResp = gen.getLMv2Response();
/* 1189 */           if ((type2Flags & 0x80) != 0) {
/* 1190 */             userSessionKey = gen.getLanManagerSessionKey();
/*      */           } else {
/* 1192 */             userSessionKey = gen.getNTLMv2UserSessionKey();
/*      */           }
/*      */         
/*      */         }
/* 1196 */         else if ((type2Flags & 0x80000) != 0) {
/*      */           
/* 1198 */           this.ntResp = gen.getNTLM2SessionResponse();
/* 1199 */           this.lmResp = gen.getLM2SessionResponse();
/* 1200 */           if ((type2Flags & 0x80) != 0) {
/* 1201 */             userSessionKey = gen.getLanManagerSessionKey();
/*      */           } else {
/* 1203 */             userSessionKey = gen.getNTLM2SessionResponseUserSessionKey();
/*      */           } 
/*      */         } else {
/* 1206 */           this.ntResp = gen.getNTLMResponse();
/* 1207 */           this.lmResp = gen.getLMResponse();
/* 1208 */           if ((type2Flags & 0x80) != 0) {
/* 1209 */             userSessionKey = gen.getLanManagerSessionKey();
/*      */           } else {
/* 1211 */             userSessionKey = gen.getNTLMUserSessionKey();
/*      */           }
/*      */         
/*      */         } 
/* 1215 */       } catch (NTLMEngineException e) {
/*      */ 
/*      */         
/* 1218 */         this.ntResp = new byte[0];
/* 1219 */         this.lmResp = gen.getLMResponse();
/* 1220 */         if ((type2Flags & 0x80) != 0) {
/* 1221 */           userSessionKey = gen.getLanManagerSessionKey();
/*      */         } else {
/* 1223 */           userSessionKey = gen.getLMUserSessionKey();
/*      */         } 
/*      */       } 
/*      */       
/* 1227 */       if ((type2Flags & 0x10) != 0) {
/* 1228 */         if ((type2Flags & 0x40000000) != 0) {
/* 1229 */           this.sessionKey = NTLMEngineImpl.RC4(gen.getSecondaryKey(), userSessionKey);
/*      */         } else {
/* 1231 */           this.sessionKey = userSessionKey;
/*      */         } 
/*      */       } else {
/* 1234 */         this.sessionKey = null;
/*      */       } 
/* 1236 */       if (NTLMEngineImpl.UNICODE_LITTLE_UNMARKED == null) {
/* 1237 */         throw new NTLMEngineException("Unicode not supported");
/*      */       }
/* 1239 */       this.hostBytes = (unqualifiedHost != null) ? unqualifiedHost.getBytes(NTLMEngineImpl.UNICODE_LITTLE_UNMARKED) : null;
/* 1240 */       this.domainBytes = (unqualifiedDomain != null) ? unqualifiedDomain.toUpperCase(Locale.ROOT).getBytes(NTLMEngineImpl.UNICODE_LITTLE_UNMARKED) : null;
/*      */       
/* 1242 */       this.userBytes = user.getBytes(NTLMEngineImpl.UNICODE_LITTLE_UNMARKED);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     String getResponse() {
/* 1248 */       int sessionKeyLen, ntRespLen = this.ntResp.length;
/* 1249 */       int lmRespLen = this.lmResp.length;
/*      */       
/* 1251 */       int domainLen = (this.domainBytes != null) ? this.domainBytes.length : 0;
/* 1252 */       int hostLen = (this.hostBytes != null) ? this.hostBytes.length : 0;
/* 1253 */       int userLen = this.userBytes.length;
/*      */       
/* 1255 */       if (this.sessionKey != null) {
/* 1256 */         sessionKeyLen = this.sessionKey.length;
/*      */       } else {
/* 1258 */         sessionKeyLen = 0;
/*      */       } 
/*      */ 
/*      */       
/* 1262 */       int lmRespOffset = 72;
/* 1263 */       int ntRespOffset = 72 + lmRespLen;
/* 1264 */       int domainOffset = ntRespOffset + ntRespLen;
/* 1265 */       int userOffset = domainOffset + domainLen;
/* 1266 */       int hostOffset = userOffset + userLen;
/* 1267 */       int sessionKeyOffset = hostOffset + hostLen;
/* 1268 */       int finalLength = sessionKeyOffset + sessionKeyLen;
/*      */ 
/*      */       
/* 1271 */       prepareResponse(finalLength, 3);
/*      */ 
/*      */       
/* 1274 */       addUShort(lmRespLen);
/* 1275 */       addUShort(lmRespLen);
/*      */ 
/*      */       
/* 1278 */       addULong(72);
/*      */ 
/*      */       
/* 1281 */       addUShort(ntRespLen);
/* 1282 */       addUShort(ntRespLen);
/*      */ 
/*      */       
/* 1285 */       addULong(ntRespOffset);
/*      */ 
/*      */       
/* 1288 */       addUShort(domainLen);
/* 1289 */       addUShort(domainLen);
/*      */ 
/*      */       
/* 1292 */       addULong(domainOffset);
/*      */ 
/*      */       
/* 1295 */       addUShort(userLen);
/* 1296 */       addUShort(userLen);
/*      */ 
/*      */       
/* 1299 */       addULong(userOffset);
/*      */ 
/*      */       
/* 1302 */       addUShort(hostLen);
/* 1303 */       addUShort(hostLen);
/*      */ 
/*      */       
/* 1306 */       addULong(hostOffset);
/*      */ 
/*      */       
/* 1309 */       addUShort(sessionKeyLen);
/* 1310 */       addUShort(sessionKeyLen);
/*      */ 
/*      */       
/* 1313 */       addULong(sessionKeyOffset);
/*      */ 
/*      */       
/* 1316 */       addULong(this.type2Flags & 0x80 | this.type2Flags & 0x200 | this.type2Flags & 0x80000 | 0x2000000 | this.type2Flags & 0x8000 | this.type2Flags & 0x20 | this.type2Flags & 0x10 | this.type2Flags & 0x20000000 | this.type2Flags & Integer.MIN_VALUE | this.type2Flags & 0x40000000 | this.type2Flags & 0x800000 | this.type2Flags & 0x1 | this.type2Flags & 0x4);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1344 */       addUShort(261);
/*      */       
/* 1346 */       addULong(2600);
/*      */       
/* 1348 */       addUShort(3840);
/*      */ 
/*      */       
/* 1351 */       addBytes(this.lmResp);
/* 1352 */       addBytes(this.ntResp);
/* 1353 */       addBytes(this.domainBytes);
/* 1354 */       addBytes(this.userBytes);
/* 1355 */       addBytes(this.hostBytes);
/* 1356 */       if (this.sessionKey != null) {
/* 1357 */         addBytes(this.sessionKey);
/*      */       }
/*      */       
/* 1360 */       return super.getResponse();
/*      */     }
/*      */   }
/*      */   
/*      */   static void writeULong(byte[] buffer, int value, int offset) {
/* 1365 */     buffer[offset] = (byte)(value & 0xFF);
/* 1366 */     buffer[offset + 1] = (byte)(value >> 8 & 0xFF);
/* 1367 */     buffer[offset + 2] = (byte)(value >> 16 & 0xFF);
/* 1368 */     buffer[offset + 3] = (byte)(value >> 24 & 0xFF);
/*      */   }
/*      */   
/*      */   static int F(int x, int y, int z) {
/* 1372 */     return x & y | (x ^ 0xFFFFFFFF) & z;
/*      */   }
/*      */   
/*      */   static int G(int x, int y, int z) {
/* 1376 */     return x & y | x & z | y & z;
/*      */   }
/*      */   
/*      */   static int H(int x, int y, int z) {
/* 1380 */     return x ^ y ^ z;
/*      */   }
/*      */   
/*      */   static int rotintlft(int val, int numbits) {
/* 1384 */     return val << numbits | val >>> 32 - numbits;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   static class MD4
/*      */   {
/* 1395 */     protected int A = 1732584193;
/* 1396 */     protected int B = -271733879;
/* 1397 */     protected int C = -1732584194;
/* 1398 */     protected int D = 271733878;
/* 1399 */     protected long count = 0L;
/* 1400 */     protected byte[] dataBuffer = new byte[64];
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     void update(byte[] input) {
/* 1409 */       int curBufferPos = (int)(this.count & 0x3FL);
/* 1410 */       int inputIndex = 0;
/* 1411 */       while (input.length - inputIndex + curBufferPos >= this.dataBuffer.length) {
/*      */ 
/*      */ 
/*      */         
/* 1415 */         int transferAmt = this.dataBuffer.length - curBufferPos;
/* 1416 */         System.arraycopy(input, inputIndex, this.dataBuffer, curBufferPos, transferAmt);
/* 1417 */         this.count += transferAmt;
/* 1418 */         curBufferPos = 0;
/* 1419 */         inputIndex += transferAmt;
/* 1420 */         processBuffer();
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1425 */       if (inputIndex < input.length) {
/* 1426 */         int transferAmt = input.length - inputIndex;
/* 1427 */         System.arraycopy(input, inputIndex, this.dataBuffer, curBufferPos, transferAmt);
/* 1428 */         this.count += transferAmt;
/* 1429 */         curBufferPos += transferAmt;
/*      */       } 
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     byte[] getOutput() {
/* 1436 */       int bufferIndex = (int)(this.count & 0x3FL);
/* 1437 */       int padLen = (bufferIndex < 56) ? (56 - bufferIndex) : (120 - bufferIndex);
/* 1438 */       byte[] postBytes = new byte[padLen + 8];
/*      */ 
/*      */       
/* 1441 */       postBytes[0] = Byte.MIN_VALUE;
/*      */       
/* 1443 */       for (int i = 0; i < 8; i++) {
/* 1444 */         postBytes[padLen + i] = (byte)(int)(this.count * 8L >>> 8 * i);
/*      */       }
/*      */ 
/*      */       
/* 1448 */       update(postBytes);
/*      */ 
/*      */       
/* 1451 */       byte[] result = new byte[16];
/* 1452 */       NTLMEngineImpl.writeULong(result, this.A, 0);
/* 1453 */       NTLMEngineImpl.writeULong(result, this.B, 4);
/* 1454 */       NTLMEngineImpl.writeULong(result, this.C, 8);
/* 1455 */       NTLMEngineImpl.writeULong(result, this.D, 12);
/* 1456 */       return result;
/*      */     }
/*      */ 
/*      */     
/*      */     protected void processBuffer() {
/* 1461 */       int[] d = new int[16];
/*      */       
/* 1463 */       for (int i = 0; i < 16; i++) {
/* 1464 */         d[i] = (this.dataBuffer[i * 4] & 0xFF) + ((this.dataBuffer[i * 4 + 1] & 0xFF) << 8) + ((this.dataBuffer[i * 4 + 2] & 0xFF) << 16) + ((this.dataBuffer[i * 4 + 3] & 0xFF) << 24);
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1470 */       int AA = this.A;
/* 1471 */       int BB = this.B;
/* 1472 */       int CC = this.C;
/* 1473 */       int DD = this.D;
/* 1474 */       round1(d);
/* 1475 */       round2(d);
/* 1476 */       round3(d);
/* 1477 */       this.A += AA;
/* 1478 */       this.B += BB;
/* 1479 */       this.C += CC;
/* 1480 */       this.D += DD;
/*      */     }
/*      */ 
/*      */     
/*      */     protected void round1(int[] d) {
/* 1485 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.F(this.B, this.C, this.D) + d[0], 3);
/* 1486 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.F(this.A, this.B, this.C) + d[1], 7);
/* 1487 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.F(this.D, this.A, this.B) + d[2], 11);
/* 1488 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.F(this.C, this.D, this.A) + d[3], 19);
/*      */       
/* 1490 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.F(this.B, this.C, this.D) + d[4], 3);
/* 1491 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.F(this.A, this.B, this.C) + d[5], 7);
/* 1492 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.F(this.D, this.A, this.B) + d[6], 11);
/* 1493 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.F(this.C, this.D, this.A) + d[7], 19);
/*      */       
/* 1495 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.F(this.B, this.C, this.D) + d[8], 3);
/* 1496 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.F(this.A, this.B, this.C) + d[9], 7);
/* 1497 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.F(this.D, this.A, this.B) + d[10], 11);
/* 1498 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.F(this.C, this.D, this.A) + d[11], 19);
/*      */       
/* 1500 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.F(this.B, this.C, this.D) + d[12], 3);
/* 1501 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.F(this.A, this.B, this.C) + d[13], 7);
/* 1502 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.F(this.D, this.A, this.B) + d[14], 11);
/* 1503 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.F(this.C, this.D, this.A) + d[15], 19);
/*      */     }
/*      */     
/*      */     protected void round2(int[] d) {
/* 1507 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.G(this.B, this.C, this.D) + d[0] + 1518500249, 3);
/* 1508 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.G(this.A, this.B, this.C) + d[4] + 1518500249, 5);
/* 1509 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.G(this.D, this.A, this.B) + d[8] + 1518500249, 9);
/* 1510 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.G(this.C, this.D, this.A) + d[12] + 1518500249, 13);
/*      */       
/* 1512 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.G(this.B, this.C, this.D) + d[1] + 1518500249, 3);
/* 1513 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.G(this.A, this.B, this.C) + d[5] + 1518500249, 5);
/* 1514 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.G(this.D, this.A, this.B) + d[9] + 1518500249, 9);
/* 1515 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.G(this.C, this.D, this.A) + d[13] + 1518500249, 13);
/*      */       
/* 1517 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.G(this.B, this.C, this.D) + d[2] + 1518500249, 3);
/* 1518 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.G(this.A, this.B, this.C) + d[6] + 1518500249, 5);
/* 1519 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.G(this.D, this.A, this.B) + d[10] + 1518500249, 9);
/* 1520 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.G(this.C, this.D, this.A) + d[14] + 1518500249, 13);
/*      */       
/* 1522 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.G(this.B, this.C, this.D) + d[3] + 1518500249, 3);
/* 1523 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.G(this.A, this.B, this.C) + d[7] + 1518500249, 5);
/* 1524 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.G(this.D, this.A, this.B) + d[11] + 1518500249, 9);
/* 1525 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.G(this.C, this.D, this.A) + d[15] + 1518500249, 13);
/*      */     }
/*      */ 
/*      */     
/*      */     protected void round3(int[] d) {
/* 1530 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.H(this.B, this.C, this.D) + d[0] + 1859775393, 3);
/* 1531 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.H(this.A, this.B, this.C) + d[8] + 1859775393, 9);
/* 1532 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.H(this.D, this.A, this.B) + d[4] + 1859775393, 11);
/* 1533 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.H(this.C, this.D, this.A) + d[12] + 1859775393, 15);
/*      */       
/* 1535 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.H(this.B, this.C, this.D) + d[2] + 1859775393, 3);
/* 1536 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.H(this.A, this.B, this.C) + d[10] + 1859775393, 9);
/* 1537 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.H(this.D, this.A, this.B) + d[6] + 1859775393, 11);
/* 1538 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.H(this.C, this.D, this.A) + d[14] + 1859775393, 15);
/*      */       
/* 1540 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.H(this.B, this.C, this.D) + d[1] + 1859775393, 3);
/* 1541 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.H(this.A, this.B, this.C) + d[9] + 1859775393, 9);
/* 1542 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.H(this.D, this.A, this.B) + d[5] + 1859775393, 11);
/* 1543 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.H(this.C, this.D, this.A) + d[13] + 1859775393, 15);
/*      */       
/* 1545 */       this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.H(this.B, this.C, this.D) + d[3] + 1859775393, 3);
/* 1546 */       this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.H(this.A, this.B, this.C) + d[11] + 1859775393, 9);
/* 1547 */       this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.H(this.D, this.A, this.B) + d[7] + 1859775393, 11);
/* 1548 */       this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.H(this.C, this.D, this.A) + d[15] + 1859775393, 15);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   static class HMACMD5
/*      */   {
/*      */     protected byte[] ipad;
/*      */     
/*      */     protected byte[] opad;
/*      */     
/*      */     protected MessageDigest md5;
/*      */ 
/*      */     
/*      */     HMACMD5(byte[] input) throws NTLMEngineException {
/* 1564 */       byte[] key = input;
/*      */       try {
/* 1566 */         this.md5 = MessageDigest.getInstance("MD5");
/* 1567 */       } catch (Exception ex) {
/*      */ 
/*      */         
/* 1570 */         throw new NTLMEngineException("Error getting md5 message digest implementation: " + ex.getMessage(), ex);
/*      */       } 
/*      */ 
/*      */ 
/*      */       
/* 1575 */       this.ipad = new byte[64];
/* 1576 */       this.opad = new byte[64];
/*      */       
/* 1578 */       int keyLength = key.length;
/* 1579 */       if (keyLength > 64) {
/*      */         
/* 1581 */         this.md5.update(key);
/* 1582 */         key = this.md5.digest();
/* 1583 */         keyLength = key.length;
/*      */       } 
/* 1585 */       int i = 0;
/* 1586 */       while (i < keyLength) {
/* 1587 */         this.ipad[i] = (byte)(key[i] ^ 0x36);
/* 1588 */         this.opad[i] = (byte)(key[i] ^ 0x5C);
/* 1589 */         i++;
/*      */       } 
/* 1591 */       while (i < 64) {
/* 1592 */         this.ipad[i] = 54;
/* 1593 */         this.opad[i] = 92;
/* 1594 */         i++;
/*      */       } 
/*      */ 
/*      */       
/* 1598 */       this.md5.reset();
/* 1599 */       this.md5.update(this.ipad);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     byte[] getOutput() {
/* 1605 */       byte[] digest = this.md5.digest();
/* 1606 */       this.md5.update(this.opad);
/* 1607 */       return this.md5.digest(digest);
/*      */     }
/*      */ 
/*      */     
/*      */     void update(byte[] input) {
/* 1612 */       this.md5.update(input);
/*      */     }
/*      */ 
/*      */     
/*      */     void update(byte[] input, int offset, int length) {
/* 1617 */       this.md5.update(input, offset, length);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String generateType1Msg(String domain, String workstation) throws NTLMEngineException {
/* 1626 */     return getType1Message(workstation, domain);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String generateType3Msg(String username, String password, String domain, String workstation, String challenge) throws NTLMEngineException {
/* 1636 */     Type2Message t2m = new Type2Message(challenge);
/* 1637 */     return getType3Message(username, password, workstation, domain, t2m.getChallenge(), t2m.getFlags(), t2m.getTarget(), t2m.getTargetInfo());
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\org\apache\http\impl\auth\NTLMEngineImpl.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */