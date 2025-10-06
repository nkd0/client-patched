/*    */ package com.wurmonline.client;
/*    */ 
/*    */ import com.wurmonline.properties.Property;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum ClientProperties
/*    */ {
/* 12 */   VERSION("version", "build.properties", "LOCAL BUILD"),
/* 13 */   COMMIT("git-sha-1", "build.properties", "unknown"),
/* 14 */   BUILD_TIME("build-time", "build.properties", "unknown"),
/* 15 */   LOGIN_SERVER_HOST("login-server-host", "connection.properties", "storm.wurmonline.com"),
/* 16 */   LOGIN_SERVER_PORT("login-server-port", "connection.properties", "3801"),
/* 17 */   IS_RELEASE("release-mode", "client.properties", "false"),
/* 18 */   IS_TEST_CLIENT("test-client", "client.properties", "true"),
/* 19 */   USES_TEST_SERVER("uses-test-server", "client.properties", "true"),
/* 20 */   IS_UNSTABLE_CLIENT("unstable-client", "client.properties", "true");
/*    */   
/*    */   Property property;
/*    */ 
/*    */   
/*    */   ClientProperties(String _key, String _file, String _default) {
/* 26 */     this.property = new Property(_key, ClientProperties.class.getResource(_file), _default);
/*    */   }
/*    */ 
/*    */   
/*    */   public static String getCommitSha() {
/* 31 */     return COMMIT.getProperty().getValue().substring(0, 7);
/*    */   }
/*    */ 
/*    */   
/*    */   public static boolean isTest() {
/* 36 */     return USES_TEST_SERVER.getProperty().getBooleanValue();
/*    */   }
/*    */   
/*    */   public Property getProperty() {
/* 40 */     return this.property;
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Wurm Unlimited\WurmLauncher\client-patched.jar!\com\wurmonline\client\ClientProperties.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */