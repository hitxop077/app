package com.google.zxing;

import java.util.Map;
import p432o1.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements AXWzg4r {

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.google.zxing.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[com.google.zxing.MY3jR.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                eszJ2B0a[com.google.zxing.MY3jR.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // com.google.zxing.AXWzg4r
    public p095d1.AAnYcst eszJ2B0a(String str, com.google.zxing.MY3jR mY3jR, int i10, int i11, Map map) {
        AXWzg4r bv3FS;
        switch (MY3jR.eszJ2B0a[mY3jR.ordinal()]) {
            case 1:
                bv3FS = new p432o1.Bv3FS();
                break;
            case 2:
                bv3FS = new PGzD6265();
                break;
            case 3:
                bv3FS = new p432o1.JQAVH();
                break;
            case 4:
                bv3FS = new p432o1.JmXmcSi();
                break;
            case 5:
                bv3FS = new p700x1.AAnYcst();
                break;
            case 6:
                bv3FS = new p432o1.XbU7b();
                break;
            case 7:
                bv3FS = new p432o1.GU39Hcg();
                break;
            case 8:
                bv3FS = new p432o1.LNd998w();
                break;
            case 9:
                bv3FS = new p432o1.U080F();
                break;
            case 10:
                bv3FS = new p551s1.LNd998w();
                break;
            case 11:
                bv3FS = new p432o1.AAnYcst();
                break;
            case 12:
                bv3FS = new p185g1.AAnYcst();
                break;
            case 13:
                bv3FS = new O0.RFQ3AA8();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(mY3jR)));
        }
        return bv3FS.eszJ2B0a(str, mY3jR, i10, i11, map);
    }
}
