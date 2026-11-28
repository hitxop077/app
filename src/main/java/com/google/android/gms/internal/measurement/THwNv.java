package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class THwNv {
    public static String eszJ2B0a(QYn9P qYn9P) {
        OmqZlU omqZlU = new OmqZlU(qYn9P);
        StringBuilder sb2 = new StringBuilder(omqZlU.zza());
        for (int i10 = 0; i10 < omqZlU.zza(); i10++) {
            byte bOsx7Pl0E = omqZlU.osx7Pl0E(i10);
            if (bOsx7Pl0E == 34) {
                sb2.append("\\\"");
            } else if (bOsx7Pl0E == 39) {
                sb2.append("\\'");
            } else if (bOsx7Pl0E != 92) {
                switch (bOsx7Pl0E) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bOsx7Pl0E < 32 || bOsx7Pl0E > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bOsx7Pl0E >>> 6) & 3) + 48));
                            sb2.append((char) (((bOsx7Pl0E >>> 3) & 7) + 48));
                            sb2.append((char) ((bOsx7Pl0E & 7) + 48));
                        } else {
                            sb2.append((char) bOsx7Pl0E);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }
}
