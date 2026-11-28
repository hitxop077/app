package t3jmd7k;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Bv3FS {
    public static int aXYSYCVY(Map map) {
        List list = (List) map.get("Content-Type");
        return eszJ2B0a((list == null || list.isEmpty()) ? null : (String) list.get(0));
    }

    public static int eLbhX59K(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        return (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018b A[PHI: r16
  0x018b: PHI (r16v24 int) = 
  (r16v1 int)
  (r16v2 int)
  (r16v3 int)
  (r16v4 int)
  (r16v5 int)
  (r16v6 int)
  (r16v7 int)
  (r16v8 int)
  (r16v9 int)
  (r16v10 int)
  (r16v11 int)
  (r16v12 int)
  (r16v13 int)
  (r16v14 int)
  (r16v15 int)
  (r16v16 int)
  (r16v17 int)
  (r16v18 int)
  (r16v19 int)
  (r16v20 int)
  (r16v21 int)
  (r16v22 int)
  (r16v23 int)
  (r16v25 int)
 binds: [B:101:0x0189, B:97:0x017c, B:93:0x016f, B:89:0x0162, B:85:0x0155, B:81:0x0148, B:77:0x013b, B:73:0x012c, B:69:0x011d, B:65:0x010e, B:61:0x00ff, B:57:0x00f0, B:53:0x00e1, B:49:0x00d2, B:45:0x00c2, B:41:0x00b2, B:37:0x00a2, B:33:0x0092, B:29:0x0082, B:25:0x0072, B:21:0x0062, B:17:0x0052, B:13:0x0042, B:9:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public static int eszJ2B0a(String str) {
        int i10;
        byte b10;
        if (str == null) {
            return -1;
        }
        String strMTWLV = XR9Xco.mTWLV(str);
        strMTWLV.getClass();
        switch (strMTWLV.hashCode()) {
            case -2123537834:
                i10 = 14;
                if (!strMTWLV.equals("audio/eac3-joc")) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case -1662384011:
                i10 = 14;
                if (!strMTWLV.equals("video/mp2p")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case -1662384007:
                i10 = 14;
                if (!strMTWLV.equals("video/mp2t")) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case -1662095187:
                i10 = 14;
                if (!strMTWLV.equals("video/webm")) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case -1606874997:
                i10 = 14;
                if (!strMTWLV.equals("audio/amr-wb")) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                break;
            case -1487394660:
                i10 = 14;
                if (!strMTWLV.equals("image/jpeg")) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                break;
            case -1248337486:
                i10 = 14;
                if (!strMTWLV.equals("application/mp4")) {
                    b10 = -1;
                } else {
                    b10 = 6;
                }
                break;
            case -1004728940:
                i10 = 14;
                if (!strMTWLV.equals("text/vtt")) {
                    b10 = -1;
                } else {
                    b10 = 7;
                }
                break;
            case -387023398:
                i10 = 14;
                if (!strMTWLV.equals("audio/x-matroska")) {
                    b10 = -1;
                } else {
                    b10 = 8;
                }
                break;
            case -43467528:
                i10 = 14;
                if (!strMTWLV.equals("application/webm")) {
                    b10 = -1;
                } else {
                    b10 = 9;
                }
                break;
            case 13915911:
                i10 = 14;
                if (!strMTWLV.equals("video/x-flv")) {
                    b10 = -1;
                } else {
                    b10 = 10;
                }
                break;
            case 187078296:
                i10 = 14;
                if (!strMTWLV.equals("audio/ac3")) {
                    b10 = -1;
                } else {
                    b10 = 11;
                }
                break;
            case 187078297:
                i10 = 14;
                if (!strMTWLV.equals("audio/ac4")) {
                    b10 = -1;
                } else {
                    b10 = 12;
                }
                break;
            case 187078669:
                i10 = 14;
                if (!strMTWLV.equals("audio/amr")) {
                    b10 = -1;
                } else {
                    b10 = 13;
                }
                break;
            case 187090232:
                i10 = 14;
                if (!strMTWLV.equals("audio/mp4")) {
                    b10 = -1;
                } else {
                    b10 = 14;
                }
                break;
            case 187091926:
                i10 = 14;
                if (!strMTWLV.equals("audio/ogg")) {
                    b10 = -1;
                } else {
                    b10 = 15;
                }
                break;
            case 187099443:
                i10 = 14;
                if (!strMTWLV.equals("audio/wav")) {
                    b10 = -1;
                } else {
                    b10 = 16;
                }
                break;
            case 1331848029:
                i10 = 14;
                if (!strMTWLV.equals("video/mp4")) {
                    b10 = -1;
                } else {
                    b10 = 17;
                }
                break;
            case 1503095341:
                i10 = 14;
                if (!strMTWLV.equals("audio/3gpp")) {
                    b10 = -1;
                } else {
                    b10 = 18;
                }
                break;
            case 1504578661:
                i10 = 14;
                if (!strMTWLV.equals("audio/eac3")) {
                    b10 = -1;
                } else {
                    b10 = 19;
                }
                break;
            case 1504619009:
                i10 = 14;
                if (!strMTWLV.equals("audio/flac")) {
                    b10 = -1;
                } else {
                    b10 = 20;
                }
                break;
            case 1504831518:
                i10 = 14;
                if (!strMTWLV.equals("audio/mpeg")) {
                    b10 = -1;
                } else {
                    b10 = 21;
                }
                break;
            case 1505118770:
                i10 = 14;
                if (!strMTWLV.equals("audio/webm")) {
                    b10 = -1;
                } else {
                    b10 = 22;
                }
                break;
            case 2039520277:
                i10 = 14;
                if (!strMTWLV.equals("video/x-matroska")) {
                    b10 = -1;
                } else {
                    b10 = 23;
                }
                break;
            default:
                b10 = -1;
                i10 = 14;
                break;
        }
        switch (b10) {
            case 0:
            case 11:
            case 19:
                return 0;
            case 1:
                return 10;
            case 2:
                return 11;
            case 3:
            case 8:
            case 9:
            case 22:
            case 23:
                return 6;
            case 4:
            case 13:
            case 18:
                return 3;
            case 5:
                return i10;
            case 6:
            case 14:
            case 17:
                return 8;
            case 7:
                return 13;
            case 10:
                return 5;
            case 12:
                return 1;
            case 15:
                return 9;
            case 16:
                return 12;
            case 20:
                return 4;
            case 21:
                return 7;
            default:
                return -1;
        }
    }
}
