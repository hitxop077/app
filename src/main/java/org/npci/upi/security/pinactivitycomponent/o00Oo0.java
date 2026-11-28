package org.npci.upi.security.pinactivitycomponent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public enum o00Oo0 {
    KEY_CODE_EMPTY(1001, "Your organization key is empty. Please provide a organization key."),
    KEY_CODE_INVALID(1002, "Your organization key is invalid. Please contact your system administrator or UPI support team."),
    PUBLIC_KEY_NOT_FOUND(1003, "Public key file not found please contact your system administrator UPI support team"),
    PARSER_MIS_CONFIG(1004, "XML Parser configuration error.Keys.xml may not be formatted correctly."),
    XML_PATH_ERROR(1005, "XML File is not found or cannot be read."),
    KEYS_NOT_VALID(1006, "Keys are not valid. Please contact your system administrator UPI support team"),
    UNKNOWN_ERROR(1007, "Unknown error occurred."),
    TRUST_NOT_VALID(1008, "Trust is not valid");

    public final int OooO00o;
    public final String OooO0O0;

    o00Oo0(int i10, String str) {
        this.OooO00o = i10;
        this.OooO0O0 = str;
    }

    public int OooO0O0() {
        return this.OooO00o;
    }

    public String OooO0OO() {
        return this.OooO0O0;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.OooO00o + ": " + this.OooO0O0;
    }
}
