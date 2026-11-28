package Rt;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst extends Exception {
    public static final short REASON_CODE_CLIENT_EXCEPTION = 0;
    public static final int REASON_CODE_DUPLICATE_PROPERTY = 50005;
    public static final int REASON_CODE_INVALID_IDENTIFIER = 50000;
    public static final int REASON_CODE_INVALID_RETURN_CODE = 50001;
    public static final int REASON_CODE_INVALID_TOPIC_ALAS = 50004;
    public static final int REASON_CODE_MALFORMED_PACKET = 50002;
    public static final int REASON_CODE_UNSUPPORTED_PROTOCOL_VERSION = 50003;
    private static final long serialVersionUID = 1;
    private Throwable cause;
    private int disconnectReasonCode;
    private String disconnectReasonString;
    private int reasonCode;

    public AAnYcst(int i10) {
        this.disconnectReasonCode = 0;
        this.reasonCode = i10;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String string;
        try {
            string = ResourceBundle.getBundle("org.eclipse.paho.mqttv5.common.nls.messages").getString(Integer.toString(this.reasonCode));
        } catch (MissingResourceException unused) {
            string = "Untranslated MqttException - RC: " + this.reasonCode;
        }
        if (this.disconnectReasonCode != 0) {
            string = String.valueOf(string) + " Disconnect RC: " + this.disconnectReasonCode;
        }
        if (this.disconnectReasonString == null) {
            return string;
        }
        return String.valueOf(string) + " Disconnect Reason: " + this.disconnectReasonString;
    }

    public int getReasonCode() {
        return this.reasonCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        String str = String.valueOf(getMessage()) + " (" + this.reasonCode + ")";
        if (this.cause == null) {
            return str;
        }
        return String.valueOf(str) + " - " + this.cause.toString();
    }

    public AAnYcst(int i10, St.XbU7b xbU7b) {
        this.disconnectReasonCode = 0;
        this.reasonCode = i10;
        if (xbU7b != null) {
            this.disconnectReasonCode = xbU7b.eImdmIyv();
            if (xbU7b.mTWLV() != null) {
                this.disconnectReasonString = xbU7b.mTWLV().osx7Pl0E();
            }
        }
    }

    public AAnYcst(Throwable th2) {
        this.disconnectReasonCode = 0;
        this.reasonCode = 0;
        this.cause = th2;
    }

    public AAnYcst(int i10, Throwable th2) {
        this.disconnectReasonCode = 0;
        this.reasonCode = i10;
        this.cause = th2;
    }
}
