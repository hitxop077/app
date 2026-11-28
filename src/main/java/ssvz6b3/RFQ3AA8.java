package ssvz6b3;

import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends JmXmcSi {
    public final String aXYSYCVY;
    public final File eszJ2B0a;

    public RFQ3AA8(File file, String str) {
        if (file == null) {
            throw new NullPointerException("Null splitFile");
        }
        this.eszJ2B0a = file;
        if (str == null) {
            throw new NullPointerException("Null splitId");
        }
        this.aXYSYCVY = str;
    }

    @Override // ssvz6b3.JmXmcSi
    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JmXmcSi) {
            JmXmcSi jmXmcSi = (JmXmcSi) obj;
            if (this.eszJ2B0a.equals(jmXmcSi.eszJ2B0a()) && this.aXYSYCVY.equals(jmXmcSi.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    @Override // ssvz6b3.JmXmcSi
    public final File eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public final String toString() {
        return "SplitFileInfo{splitFile=" + this.eszJ2B0a.toString() + ", splitId=" + this.aXYSYCVY + "}";
    }
}
