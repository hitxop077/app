package net.one97.paytm.passbook.common.compose;

import Hg.CtaMap;
import Hg.CtasMap;
import Hg.SecondPartyInfo;
import Mg.PaymentHistoryTransactionItems;
import android.content.Context;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.IY86dI;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ArqY6z {
    public static final Unit aNB31q(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        fjjWA4N.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0136  */
    /* JADX WARN: Code duplicated, block: B:103:0x013b  */
    /* JADX WARN: Code duplicated, block: B:105:0x014e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0151  */
    /* JADX WARN: Code duplicated, block: B:110:0x0161  */
    /* JADX WARN: Code duplicated, block: B:113:0x0185  */
    /* JADX WARN: Code duplicated, block: B:115:0x018b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0194  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:132:0x0222  */
    /* JADX WARN: Code duplicated, block: B:135:0x0235  */
    /* JADX WARN: Code duplicated, block: B:137:0x0243  */
    /* JADX WARN: Code duplicated, block: B:139:0x024c  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02de  */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x011b A[PHI: r3 r10 r12 r13 r14
  0x011b: PHI (r3v16 androidx.compose.ui.text.ZTkvew3) = 
  (r3v10 androidx.compose.ui.text.ZTkvew3)
  (r3v9 androidx.compose.ui.text.ZTkvew3)
  (r3v9 androidx.compose.ui.text.ZTkvew3)
 binds: [B:106:0x014f, B:93:0x0117, B:94:0x0119] A[DONT_GENERATE, DONT_INLINE]
  0x011b: PHI (r10v25 int) = (r10v20 int), (r10v26 int), (r10v27 int) binds: [B:106:0x014f, B:93:0x0117, B:94:0x0119] A[DONT_GENERATE, DONT_INLINE]
  0x011b: PHI (r12v23 java.lang.Integer) = (r12v3 java.lang.Integer), (r12v2 java.lang.Integer), (r12v2 java.lang.Integer) binds: [B:106:0x014f, B:93:0x0117, B:94:0x0119] A[DONT_GENERATE, DONT_INLINE]
  0x011b: PHI (r13v15 androidx.compose.ui.text.ZTkvew3) = 
  (r13v7 androidx.compose.ui.text.ZTkvew3)
  (r13v6 androidx.compose.ui.text.ZTkvew3)
  (r13v6 androidx.compose.ui.text.ZTkvew3)
 binds: [B:106:0x014f, B:93:0x0117, B:94:0x0119] A[DONT_GENERATE, DONT_INLINE]
  0x011b: PHI (r14v8 java.lang.Integer) = (r14v4 java.lang.Integer), (r14v3 java.lang.Integer), (r14v3 java.lang.Integer) binds: [B:106:0x014f, B:93:0x0117, B:94:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0120  */
    /* JADX WARN: Code duplicated, block: B:98:0x0124  */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x00fa, please report this as an issue */
    public static final void bsO5Vo(final String strValue, final String delimiter, androidx.compose.ui.text.ZTkvew3 zTkvew3, Integer num, androidx.compose.ui.text.ZTkvew3 zTkvew4, Integer num2, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.text.ZTkvew3 zTkvew3ELbhX59K;
        Integer num3;
        androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a;
        int i13;
        Integer num4;
        int i14;
        int i15;
        androidx.compose.ui.JQAVH jqavh2;
        int i16;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Integer num5;
        final androidx.compose.ui.text.ZTkvew3 zTkvew5;
        List listSplit$default;
        final Integer num6;
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR;
        androidx.compose.ui.graphics.ANa7XE aNa7XERjljd6i;
        long jSMxPLer;
        int iMTWLV;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.ui.graphics.ANa7XE aNa7XERjljd6i2;
        long jSMxPLer2;
        int iMTWLV2;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2;
        Intrinsics.checkNotNullParameter(strValue, "strValue");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2090500946);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(strValue) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(delimiter) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                zTkvew3ELbhX59K = zTkvew3;
                int i17 = sFMiYaMK94T.mTWLV(zTkvew3ELbhX59K) ? 256 : 128;
                i12 |= i17;
            } else {
                zTkvew3ELbhX59K = zTkvew3;
            }
            i12 |= i17;
        } else {
            zTkvew3ELbhX59K = zTkvew3;
        }
        int i18 = i11 & 8;
        if (i18 == 0) {
            if ((i10 & 3072) == 0) {
                num3 = num;
                i12 |= sFMiYaMK94T.mTWLV(num3) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    zTkvew3EszJ2B0a = zTkvew4;
                    int i19 = sFMiYaMK94T.mTWLV(zTkvew3EszJ2B0a) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                    i12 |= i19;
                } else {
                    zTkvew3EszJ2B0a = zTkvew4;
                }
                i12 |= i19;
            } else {
                zTkvew3EszJ2B0a = zTkvew4;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    num4 = num2;
                    if (sFMiYaMK94T.mTWLV(num4)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    if ((i10 & 1572864) == 0) {
                        jqavh2 = jqavh;
                        if (sFMiYaMK94T.mTWLV(jqavh2)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i12 |= i16;
                    }
                    if ((i12 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                            if ((i11 & 4) != 0) {
                                zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                                i12 &= -897;
                            }
                            if (i18 != 0) {
                                num3 = null;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                                zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                            }
                            if (i13 != 0) {
                                num4 = null;
                            }
                            if (i15 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                sFMiYa2 = sFMiYaMK94T;
                                num5 = num3;
                                zTkvew5 = zTkvew3EszJ2B0a;
                            }
                            sFMiYa2.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                            }
                            listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                            if (listSplit$default.isEmpty()) {
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                                if (oTtpwHNyeBEo != null) {
                                    final Integer num7 = num4;
                                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num7, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            num6 = num4;
                            sFMiYa2.rJCQt16(665670807);
                            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                            androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub = zTkvew3ELbhX59K.yxejkub();
                            androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN = zTkvew3ELbhX59K.q1ORKN();
                            long jUYRSwDm = zTkvew3ELbhX59K.uYRSwDm();
                            androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt16 = zTkvew3ELbhX59K.rJCQt16();
                            if (num5 == null) {
                                aNa7XERjljd6i = null;
                            } else {
                                aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                            }
                            if (aNa7XERjljd6i == null) {
                                jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                            } else {
                                jSMxPLer = aNa7XERjljd6i.sMxPLer();
                            }
                            iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm, zKBAdRJCQt16, iMpOqqnYxejkub, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                            try {
                                mY3jR.zPJpxWz((String) listSplit$default.get(0));
                                Unit unit = Unit.INSTANCE;
                                mY3jR.uTIfLNK0(iMTWLV);
                                sFMiYa2.rJCQt16(665685309);
                                if (listSplit$default.size() > 1) {
                                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub2 = zTkvew5.yxejkub();
                                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN2 = zTkvew5.q1ORKN();
                                    long jUYRSwDm2 = zTkvew5.uYRSwDm();
                                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt17 = zTkvew5.rJCQt16();
                                    aNa7XERjljd6i2 = num6 != null ? androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num6.intValue(), sFMiYa2, 0)) : null;
                                    if (aNa7XERjljd6i2 == null) {
                                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                                    } else {
                                        jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                                    }
                                    iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm2, zKBAdRJCQt17, iMpOqqnYxejkub2, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN2, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                                    try {
                                        mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                                        mY3jR.uTIfLNK0(iMTWLV2);
                                    } catch (Throwable th2) {
                                        mY3jR.uTIfLNK0(iMTWLV2);
                                        throw th2;
                                    }
                                }
                                sFMiYa2.uYRSwDm();
                                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                                androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = mY3jR.rJCQt16();
                                sFMiYa2.uYRSwDm();
                                sFMiYa3 = sFMiYa2;
                                androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt16, jqavh5, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                                jqavh4 = jqavh5;
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            } catch (Throwable th3) {
                                mY3jR.uTIfLNK0(iMTWLV);
                                throw th3;
                            }
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                        }
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                        sFMiYa2.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                        }
                        listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                        if (listSplit$default.isEmpty()) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final Integer num8 = num4;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num8, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        num6 = num4;
                        sFMiYa2.rJCQt16(665670807);
                        mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                        androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub3 = zTkvew3ELbhX59K.yxejkub();
                        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN3 = zTkvew3ELbhX59K.q1ORKN();
                        long jUYRSwDm3 = zTkvew3ELbhX59K.uYRSwDm();
                        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt18 = zTkvew3ELbhX59K.rJCQt16();
                        if (num5 == null) {
                            aNa7XERjljd6i = null;
                        } else {
                            aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                        }
                        if (aNa7XERjljd6i == null) {
                            jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                        } else {
                            jSMxPLer = aNa7XERjljd6i.sMxPLer();
                        }
                        iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm3, zKBAdRJCQt18, iMpOqqnYxejkub3, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN3, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                        mY3jR.zPJpxWz((String) listSplit$default.get(0));
                        Unit unit2 = Unit.INSTANCE;
                        mY3jR.uTIfLNK0(iMTWLV);
                        sFMiYa2.rJCQt16(665685309);
                        if (listSplit$default.size() > 1) {
                            androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub4 = zTkvew5.yxejkub();
                            androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN4 = zTkvew5.q1ORKN();
                            long jUYRSwDm4 = zTkvew5.uYRSwDm();
                            androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt19 = zTkvew5.rJCQt16();
                            if (num6 != null) {
                            }
                            if (aNa7XERjljd6i2 == null) {
                                jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                            } else {
                                jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                            }
                            iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm4, zKBAdRJCQt19, iMpOqqnYxejkub4, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN4, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                            mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                            mY3jR.uTIfLNK0(iMTWLV2);
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                        androidx.compose.ui.text.LNd998w lNd998wRJCQt17 = mY3jR.rJCQt16();
                        sFMiYa2.uYRSwDm();
                        sFMiYa3 = sFMiYa2;
                        androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt17, jqavh6, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                        jqavh4 = jqavh6;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        sFMiYa3 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        num6 = num4;
                        jqavh4 = jqavh2;
                        num5 = num3;
                    }
                    oTtpwHNyeBEo2 = sFMiYa3.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Wl27nX2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ArqY6z.c1pvtY(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num6, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 1572864;
                jqavh2 = jqavh;
                if ((i12 & 599187) == 599186) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    } else {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                    }
                    listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                    if (listSplit$default.isEmpty()) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Integer num9 = num4;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num9, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    num6 = num4;
                    sFMiYa2.rJCQt16(665670807);
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub5 = zTkvew3ELbhX59K.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN5 = zTkvew3ELbhX59K.q1ORKN();
                    long jUYRSwDm5 = zTkvew3ELbhX59K.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt110 = zTkvew3ELbhX59K.rJCQt16();
                    if (num5 == null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                    }
                    if (aNa7XERjljd6i == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer = aNa7XERjljd6i.sMxPLer();
                    }
                    iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm5, zKBAdRJCQt110, iMpOqqnYxejkub5, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN5, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz((String) listSplit$default.get(0));
                    Unit unit3 = Unit.INSTANCE;
                    mY3jR.uTIfLNK0(iMTWLV);
                    sFMiYa2.rJCQt16(665685309);
                    if (listSplit$default.size() > 1) {
                        androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub6 = zTkvew5.yxejkub();
                        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN6 = zTkvew5.q1ORKN();
                        long jUYRSwDm6 = zTkvew5.uYRSwDm();
                        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt111 = zTkvew5.rJCQt16();
                        if (num6 != null) {
                        }
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                        } else {
                            jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                        }
                        iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm6, zKBAdRJCQt111, iMpOqqnYxejkub6, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN6, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                        mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                        mY3jR.uTIfLNK0(iMTWLV2);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                    androidx.compose.ui.text.LNd998w lNd998wRJCQt18 = mY3jR.rJCQt16();
                    sFMiYa2.uYRSwDm();
                    sFMiYa3 = sFMiYa2;
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt18, jqavh7, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                    jqavh4 = jqavh7;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    } else {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                    }
                    listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                    if (listSplit$default.isEmpty()) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Integer num10 = num4;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num10, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    num6 = num4;
                    sFMiYa2.rJCQt16(665670807);
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub7 = zTkvew3ELbhX59K.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN7 = zTkvew3ELbhX59K.q1ORKN();
                    long jUYRSwDm7 = zTkvew3ELbhX59K.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt112 = zTkvew3ELbhX59K.rJCQt16();
                    if (num5 == null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                    }
                    if (aNa7XERjljd6i == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer = aNa7XERjljd6i.sMxPLer();
                    }
                    iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm7, zKBAdRJCQt112, iMpOqqnYxejkub7, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN7, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz((String) listSplit$default.get(0));
                    Unit unit4 = Unit.INSTANCE;
                    mY3jR.uTIfLNK0(iMTWLV);
                    sFMiYa2.rJCQt16(665685309);
                    if (listSplit$default.size() > 1) {
                        androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub8 = zTkvew5.yxejkub();
                        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN8 = zTkvew5.q1ORKN();
                        long jUYRSwDm8 = zTkvew5.uYRSwDm();
                        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt113 = zTkvew5.rJCQt16();
                        if (num6 != null) {
                        }
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                        } else {
                            jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                        }
                        iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm8, zKBAdRJCQt113, iMpOqqnYxejkub8, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN8, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                        mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                        mY3jR.uTIfLNK0(iMTWLV2);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                    androidx.compose.ui.text.LNd998w lNd998wRJCQt19 = mY3jR.rJCQt16();
                    sFMiYa2.uYRSwDm();
                    sFMiYa3 = sFMiYa2;
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt19, jqavh8, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                    jqavh4 = jqavh8;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                oTtpwHNyeBEo2 = sFMiYa3.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Wl27nX2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ArqY6z.c1pvtY(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num6, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            num4 = num2;
            i15 = i11 & 64;
            if (i15 != 0) {
                if ((i10 & 1572864) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i12 |= i16;
                }
                if ((i12 & 599187) == 599186) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    } else {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                    }
                    listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                    if (listSplit$default.isEmpty()) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Integer num11 = num4;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num11, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    num6 = num4;
                    sFMiYa2.rJCQt16(665670807);
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub9 = zTkvew3ELbhX59K.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN9 = zTkvew3ELbhX59K.q1ORKN();
                    long jUYRSwDm9 = zTkvew3ELbhX59K.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt114 = zTkvew3ELbhX59K.rJCQt16();
                    if (num5 == null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                    }
                    if (aNa7XERjljd6i == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer = aNa7XERjljd6i.sMxPLer();
                    }
                    iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm9, zKBAdRJCQt114, iMpOqqnYxejkub9, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN9, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz((String) listSplit$default.get(0));
                    Unit unit5 = Unit.INSTANCE;
                    mY3jR.uTIfLNK0(iMTWLV);
                    sFMiYa2.rJCQt16(665685309);
                    if (listSplit$default.size() > 1) {
                        androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub10 = zTkvew5.yxejkub();
                        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN10 = zTkvew5.q1ORKN();
                        long jUYRSwDm10 = zTkvew5.uYRSwDm();
                        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt115 = zTkvew5.rJCQt16();
                        if (num6 != null) {
                        }
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                        } else {
                            jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                        }
                        iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm10, zKBAdRJCQt115, iMpOqqnYxejkub10, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN10, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                        mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                        mY3jR.uTIfLNK0(iMTWLV2);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                    androidx.compose.ui.text.LNd998w lNd998wRJCQt110 = mY3jR.rJCQt16();
                    sFMiYa2.uYRSwDm();
                    sFMiYa3 = sFMiYa2;
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt110, jqavh9, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                    jqavh4 = jqavh9;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    } else {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                    }
                    listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                    if (listSplit$default.isEmpty()) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Integer num12 = num4;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num12, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    num6 = num4;
                    sFMiYa2.rJCQt16(665670807);
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub11 = zTkvew3ELbhX59K.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN11 = zTkvew3ELbhX59K.q1ORKN();
                    long jUYRSwDm11 = zTkvew3ELbhX59K.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt116 = zTkvew3ELbhX59K.rJCQt16();
                    if (num5 == null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                    }
                    if (aNa7XERjljd6i == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer = aNa7XERjljd6i.sMxPLer();
                    }
                    iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm11, zKBAdRJCQt116, iMpOqqnYxejkub11, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN11, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz((String) listSplit$default.get(0));
                    Unit unit6 = Unit.INSTANCE;
                    mY3jR.uTIfLNK0(iMTWLV);
                    sFMiYa2.rJCQt16(665685309);
                    if (listSplit$default.size() > 1) {
                        androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub12 = zTkvew5.yxejkub();
                        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN12 = zTkvew5.q1ORKN();
                        long jUYRSwDm12 = zTkvew5.uYRSwDm();
                        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt117 = zTkvew5.rJCQt16();
                        if (num6 != null) {
                        }
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                        } else {
                            jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                        }
                        iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm12, zKBAdRJCQt117, iMpOqqnYxejkub12, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN12, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                        mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                        mY3jR.uTIfLNK0(iMTWLV2);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                    androidx.compose.ui.text.LNd998w lNd998wRJCQt111 = mY3jR.rJCQt16();
                    sFMiYa2.uYRSwDm();
                    sFMiYa3 = sFMiYa2;
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt111, jqavh10, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                    jqavh4 = jqavh10;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                oTtpwHNyeBEo2 = sFMiYa3.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Wl27nX2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ArqY6z.c1pvtY(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num6, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 1572864;
            jqavh2 = jqavh;
            if ((i12 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                }
                listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                if (listSplit$default.isEmpty()) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Integer num13 = num4;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num13, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                num6 = num4;
                sFMiYa2.rJCQt16(665670807);
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub13 = zTkvew3ELbhX59K.yxejkub();
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN13 = zTkvew3ELbhX59K.q1ORKN();
                long jUYRSwDm13 = zTkvew3ELbhX59K.uYRSwDm();
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt118 = zTkvew3ELbhX59K.rJCQt16();
                if (num5 == null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                }
                if (aNa7XERjljd6i == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                } else {
                    jSMxPLer = aNa7XERjljd6i.sMxPLer();
                }
                iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm13, zKBAdRJCQt118, iMpOqqnYxejkub13, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN13, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz((String) listSplit$default.get(0));
                Unit unit7 = Unit.INSTANCE;
                mY3jR.uTIfLNK0(iMTWLV);
                sFMiYa2.rJCQt16(665685309);
                if (listSplit$default.size() > 1) {
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub14 = zTkvew5.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN14 = zTkvew5.q1ORKN();
                    long jUYRSwDm14 = zTkvew5.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt119 = zTkvew5.rJCQt16();
                    if (num6 != null) {
                    }
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                    }
                    iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm14, zKBAdRJCQt119, iMpOqqnYxejkub14, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN14, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                    mY3jR.uTIfLNK0(iMTWLV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                androidx.compose.ui.text.LNd998w lNd998wRJCQt112 = mY3jR.rJCQt16();
                sFMiYa2.uYRSwDm();
                sFMiYa3 = sFMiYa2;
                androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt112, jqavh11, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                jqavh4 = jqavh11;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                }
                listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                if (listSplit$default.isEmpty()) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Integer num14 = num4;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num14, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                num6 = num4;
                sFMiYa2.rJCQt16(665670807);
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub15 = zTkvew3ELbhX59K.yxejkub();
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN15 = zTkvew3ELbhX59K.q1ORKN();
                long jUYRSwDm15 = zTkvew3ELbhX59K.uYRSwDm();
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1110 = zTkvew3ELbhX59K.rJCQt16();
                if (num5 == null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                }
                if (aNa7XERjljd6i == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                } else {
                    jSMxPLer = aNa7XERjljd6i.sMxPLer();
                }
                iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm15, zKBAdRJCQt1110, iMpOqqnYxejkub15, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN15, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz((String) listSplit$default.get(0));
                Unit unit8 = Unit.INSTANCE;
                mY3jR.uTIfLNK0(iMTWLV);
                sFMiYa2.rJCQt16(665685309);
                if (listSplit$default.size() > 1) {
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub16 = zTkvew5.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN16 = zTkvew5.q1ORKN();
                    long jUYRSwDm16 = zTkvew5.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1111 = zTkvew5.rJCQt16();
                    if (num6 != null) {
                    }
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                    }
                    iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm16, zKBAdRJCQt1111, iMpOqqnYxejkub16, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN16, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                    mY3jR.uTIfLNK0(iMTWLV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                androidx.compose.ui.text.LNd998w lNd998wRJCQt113 = mY3jR.rJCQt16();
                sFMiYa2.uYRSwDm();
                sFMiYa3 = sFMiYa2;
                androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt113, jqavh12, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                jqavh4 = jqavh12;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo2 = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Wl27nX2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ArqY6z.c1pvtY(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num6, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        num3 = num;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                zTkvew3EszJ2B0a = zTkvew4;
                if (sFMiYaMK94T.mTWLV(zTkvew3EszJ2B0a)) {
                }
                i12 |= i19;
            } else {
                zTkvew3EszJ2B0a = zTkvew4;
            }
            i12 |= i19;
        } else {
            zTkvew3EszJ2B0a = zTkvew4;
        }
        i13 = i11 & 32;
        if (i13 != 0) {
            if ((196608 & i10) == 0) {
                num4 = num2;
                if (sFMiYaMK94T.mTWLV(num4)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i12 |= i14;
            }
            i15 = i11 & 64;
            if (i15 != 0) {
                if ((i10 & 1572864) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i12 |= i16;
                }
                if ((i12 & 599187) == 599186) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    } else {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                    }
                    listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                    if (listSplit$default.isEmpty()) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Integer num15 = num4;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num15, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    num6 = num4;
                    sFMiYa2.rJCQt16(665670807);
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub17 = zTkvew3ELbhX59K.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN17 = zTkvew3ELbhX59K.q1ORKN();
                    long jUYRSwDm17 = zTkvew3ELbhX59K.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1112 = zTkvew3ELbhX59K.rJCQt16();
                    if (num5 == null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                    }
                    if (aNa7XERjljd6i == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer = aNa7XERjljd6i.sMxPLer();
                    }
                    iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm17, zKBAdRJCQt1112, iMpOqqnYxejkub17, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN17, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz((String) listSplit$default.get(0));
                    Unit unit9 = Unit.INSTANCE;
                    mY3jR.uTIfLNK0(iMTWLV);
                    sFMiYa2.rJCQt16(665685309);
                    if (listSplit$default.size() > 1) {
                        androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub18 = zTkvew5.yxejkub();
                        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN18 = zTkvew5.q1ORKN();
                        long jUYRSwDm18 = zTkvew5.uYRSwDm();
                        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1113 = zTkvew5.rJCQt16();
                        if (num6 != null) {
                        }
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                        } else {
                            jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                        }
                        iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm18, zKBAdRJCQt1113, iMpOqqnYxejkub18, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN18, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                        mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                        mY3jR.uTIfLNK0(iMTWLV2);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                    androidx.compose.ui.text.LNd998w lNd998wRJCQt114 = mY3jR.rJCQt16();
                    sFMiYa2.uYRSwDm();
                    sFMiYa3 = sFMiYa2;
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt114, jqavh13, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                    jqavh4 = jqavh13;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    } else {
                        if ((i11 & 4) != 0) {
                            zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                            i12 &= -897;
                        }
                        if (i18 != 0) {
                            num3 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        }
                        if (i13 != 0) {
                            num4 = null;
                        }
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            sFMiYa2 = sFMiYaMK94T;
                            num5 = num3;
                            zTkvew5 = zTkvew3EszJ2B0a;
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                            zTkvew5 = zTkvew3EszJ2B0a;
                            jqavh3 = jqavh2;
                            num5 = num3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                    }
                    listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                    if (listSplit$default.isEmpty()) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final Integer num16 = num4;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num16, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    num6 = num4;
                    sFMiYa2.rJCQt16(665670807);
                    mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub19 = zTkvew3ELbhX59K.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN19 = zTkvew3ELbhX59K.q1ORKN();
                    long jUYRSwDm19 = zTkvew3ELbhX59K.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1114 = zTkvew3ELbhX59K.rJCQt16();
                    if (num5 == null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                    }
                    if (aNa7XERjljd6i == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer = aNa7XERjljd6i.sMxPLer();
                    }
                    iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm19, zKBAdRJCQt1114, iMpOqqnYxejkub19, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN19, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz((String) listSplit$default.get(0));
                    Unit unit10 = Unit.INSTANCE;
                    mY3jR.uTIfLNK0(iMTWLV);
                    sFMiYa2.rJCQt16(665685309);
                    if (listSplit$default.size() > 1) {
                        androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub110 = zTkvew5.yxejkub();
                        androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN110 = zTkvew5.q1ORKN();
                        long jUYRSwDm110 = zTkvew5.uYRSwDm();
                        androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1115 = zTkvew5.rJCQt16();
                        if (num6 != null) {
                        }
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                        } else {
                            jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                        }
                        iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm110, zKBAdRJCQt1115, iMpOqqnYxejkub110, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN110, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                        mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                        mY3jR.uTIfLNK0(iMTWLV2);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                    androidx.compose.ui.text.LNd998w lNd998wRJCQt115 = mY3jR.rJCQt16();
                    sFMiYa2.uYRSwDm();
                    sFMiYa3 = sFMiYa2;
                    androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt115, jqavh14, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                    jqavh4 = jqavh14;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                oTtpwHNyeBEo2 = sFMiYa3.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Wl27nX2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ArqY6z.c1pvtY(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num6, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 1572864;
            jqavh2 = jqavh;
            if ((i12 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                }
                listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                if (listSplit$default.isEmpty()) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Integer num17 = num4;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num17, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                num6 = num4;
                sFMiYa2.rJCQt16(665670807);
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub111 = zTkvew3ELbhX59K.yxejkub();
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN111 = zTkvew3ELbhX59K.q1ORKN();
                long jUYRSwDm111 = zTkvew3ELbhX59K.uYRSwDm();
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1116 = zTkvew3ELbhX59K.rJCQt16();
                if (num5 == null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                }
                if (aNa7XERjljd6i == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                } else {
                    jSMxPLer = aNa7XERjljd6i.sMxPLer();
                }
                iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm111, zKBAdRJCQt1116, iMpOqqnYxejkub111, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN111, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz((String) listSplit$default.get(0));
                Unit unit11 = Unit.INSTANCE;
                mY3jR.uTIfLNK0(iMTWLV);
                sFMiYa2.rJCQt16(665685309);
                if (listSplit$default.size() > 1) {
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub112 = zTkvew5.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN112 = zTkvew5.q1ORKN();
                    long jUYRSwDm112 = zTkvew5.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1117 = zTkvew5.rJCQt16();
                    if (num6 != null) {
                    }
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                    }
                    iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm112, zKBAdRJCQt1117, iMpOqqnYxejkub112, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN112, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                    mY3jR.uTIfLNK0(iMTWLV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                androidx.compose.ui.text.LNd998w lNd998wRJCQt116 = mY3jR.rJCQt16();
                sFMiYa2.uYRSwDm();
                sFMiYa3 = sFMiYa2;
                androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt116, jqavh15, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                jqavh4 = jqavh15;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                }
                listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                if (listSplit$default.isEmpty()) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Integer num18 = num4;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num18, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                num6 = num4;
                sFMiYa2.rJCQt16(665670807);
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub113 = zTkvew3ELbhX59K.yxejkub();
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN113 = zTkvew3ELbhX59K.q1ORKN();
                long jUYRSwDm113 = zTkvew3ELbhX59K.uYRSwDm();
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1118 = zTkvew3ELbhX59K.rJCQt16();
                if (num5 == null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                }
                if (aNa7XERjljd6i == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                } else {
                    jSMxPLer = aNa7XERjljd6i.sMxPLer();
                }
                iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm113, zKBAdRJCQt1118, iMpOqqnYxejkub113, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN113, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz((String) listSplit$default.get(0));
                Unit unit12 = Unit.INSTANCE;
                mY3jR.uTIfLNK0(iMTWLV);
                sFMiYa2.rJCQt16(665685309);
                if (listSplit$default.size() > 1) {
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub114 = zTkvew5.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN114 = zTkvew5.q1ORKN();
                    long jUYRSwDm114 = zTkvew5.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt1119 = zTkvew5.rJCQt16();
                    if (num6 != null) {
                    }
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                    }
                    iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm114, zKBAdRJCQt1119, iMpOqqnYxejkub114, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN114, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                    mY3jR.uTIfLNK0(iMTWLV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                androidx.compose.ui.text.LNd998w lNd998wRJCQt117 = mY3jR.rJCQt16();
                sFMiYa2.uYRSwDm();
                sFMiYa3 = sFMiYa2;
                androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt117, jqavh16, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                jqavh4 = jqavh16;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo2 = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Wl27nX2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ArqY6z.c1pvtY(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num6, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 196608;
        num4 = num2;
        i15 = i11 & 64;
        if (i15 != 0) {
            if ((i10 & 1572864) == 0) {
                jqavh2 = jqavh;
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i12 |= i16;
            }
            if ((i12 & 599187) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                }
                listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                if (listSplit$default.isEmpty()) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Integer num19 = num4;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num19, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                num6 = num4;
                sFMiYa2.rJCQt16(665670807);
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub115 = zTkvew3ELbhX59K.yxejkub();
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN115 = zTkvew3ELbhX59K.q1ORKN();
                long jUYRSwDm115 = zTkvew3ELbhX59K.uYRSwDm();
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt11110 = zTkvew3ELbhX59K.rJCQt16();
                if (num5 == null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                }
                if (aNa7XERjljd6i == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                } else {
                    jSMxPLer = aNa7XERjljd6i.sMxPLer();
                }
                iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm115, zKBAdRJCQt11110, iMpOqqnYxejkub115, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN115, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz((String) listSplit$default.get(0));
                Unit unit13 = Unit.INSTANCE;
                mY3jR.uTIfLNK0(iMTWLV);
                sFMiYa2.rJCQt16(665685309);
                if (listSplit$default.size() > 1) {
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub116 = zTkvew5.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN116 = zTkvew5.q1ORKN();
                    long jUYRSwDm116 = zTkvew5.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt11111 = zTkvew5.rJCQt16();
                    if (num6 != null) {
                    }
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                    }
                    iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm116, zKBAdRJCQt11111, iMpOqqnYxejkub116, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN116, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                    mY3jR.uTIfLNK0(iMTWLV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                androidx.compose.ui.text.LNd998w lNd998wRJCQt118 = mY3jR.rJCQt16();
                sFMiYa2.uYRSwDm();
                sFMiYa3 = sFMiYa2;
                androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt118, jqavh17, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                jqavh4 = jqavh17;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                } else {
                    if ((i11 & 4) != 0) {
                        zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                        i12 &= -897;
                    }
                    if (i18 != 0) {
                        num3 = null;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    }
                    if (i13 != 0) {
                        num4 = null;
                    }
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        sFMiYa2 = sFMiYaMK94T;
                        num5 = num3;
                        zTkvew5 = zTkvew3EszJ2B0a;
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                        zTkvew5 = zTkvew3EszJ2B0a;
                        jqavh3 = jqavh2;
                        num5 = num3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
                }
                listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
                if (listSplit$default.isEmpty()) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Integer num110 = num4;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num110, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                num6 = num4;
                sFMiYa2.rJCQt16(665670807);
                mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub117 = zTkvew3ELbhX59K.yxejkub();
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN117 = zTkvew3ELbhX59K.q1ORKN();
                long jUYRSwDm117 = zTkvew3ELbhX59K.uYRSwDm();
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt11112 = zTkvew3ELbhX59K.rJCQt16();
                if (num5 == null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
                }
                if (aNa7XERjljd6i == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                } else {
                    jSMxPLer = aNa7XERjljd6i.sMxPLer();
                }
                iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm117, zKBAdRJCQt11112, iMpOqqnYxejkub117, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN117, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz((String) listSplit$default.get(0));
                Unit unit14 = Unit.INSTANCE;
                mY3jR.uTIfLNK0(iMTWLV);
                sFMiYa2.rJCQt16(665685309);
                if (listSplit$default.size() > 1) {
                    androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub118 = zTkvew5.yxejkub();
                    androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN118 = zTkvew5.q1ORKN();
                    long jUYRSwDm118 = zTkvew5.uYRSwDm();
                    androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt11113 = zTkvew5.rJCQt16();
                    if (num6 != null) {
                    }
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                    } else {
                        jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                    }
                    iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm118, zKBAdRJCQt11113, iMpOqqnYxejkub118, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN118, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                    mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                    mY3jR.uTIfLNK0(iMTWLV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh18 = jqavh3;
                androidx.compose.ui.text.LNd998w lNd998wRJCQt119 = mY3jR.rJCQt16();
                sFMiYa2.uYRSwDm();
                sFMiYa3 = sFMiYa2;
                androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt119, jqavh18, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
                jqavh4 = jqavh18;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo2 = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Wl27nX2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ArqY6z.c1pvtY(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num6, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 1572864;
        jqavh2 = jqavh;
        if ((i12 & 599187) == 599186) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 4) != 0) {
                    zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                    i12 &= -897;
                }
                if (i18 != 0) {
                    num3 = null;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                }
                if (i13 != 0) {
                    num4 = null;
                }
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    sFMiYa2 = sFMiYaMK94T;
                    num5 = num3;
                    zTkvew5 = zTkvew3EszJ2B0a;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    zTkvew5 = zTkvew3EszJ2B0a;
                    jqavh3 = jqavh2;
                    num5 = num3;
                }
            } else {
                if ((i11 & 4) != 0) {
                    zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                    i12 &= -897;
                }
                if (i18 != 0) {
                    num3 = null;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                }
                if (i13 != 0) {
                    num4 = null;
                }
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    sFMiYa2 = sFMiYaMK94T;
                    num5 = num3;
                    zTkvew5 = zTkvew3EszJ2B0a;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    zTkvew5 = zTkvew3EszJ2B0a;
                    jqavh3 = jqavh2;
                    num5 = num3;
                }
            }
            sFMiYa2.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
            }
            listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
            if (listSplit$default.isEmpty()) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final Integer num111 = num4;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num111, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            num6 = num4;
            sFMiYa2.rJCQt16(665670807);
            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub119 = zTkvew3ELbhX59K.yxejkub();
            androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN119 = zTkvew3ELbhX59K.q1ORKN();
            long jUYRSwDm119 = zTkvew3ELbhX59K.uYRSwDm();
            androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt11114 = zTkvew3ELbhX59K.rJCQt16();
            if (num5 == null) {
                aNa7XERjljd6i = null;
            } else {
                aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
            }
            if (aNa7XERjljd6i == null) {
                jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
            } else {
                jSMxPLer = aNa7XERjljd6i.sMxPLer();
            }
            iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm119, zKBAdRJCQt11114, iMpOqqnYxejkub119, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN119, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
            mY3jR.zPJpxWz((String) listSplit$default.get(0));
            Unit unit15 = Unit.INSTANCE;
            mY3jR.uTIfLNK0(iMTWLV);
            sFMiYa2.rJCQt16(665685309);
            if (listSplit$default.size() > 1) {
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub1110 = zTkvew5.yxejkub();
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN1110 = zTkvew5.q1ORKN();
                long jUYRSwDm1110 = zTkvew5.uYRSwDm();
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt11115 = zTkvew5.rJCQt16();
                if (num6 != null) {
                }
                if (aNa7XERjljd6i2 == null) {
                    jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                } else {
                    jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                }
                iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm1110, zKBAdRJCQt11115, iMpOqqnYxejkub1110, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN1110, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                mY3jR.uTIfLNK0(iMTWLV2);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh19 = jqavh3;
            androidx.compose.ui.text.LNd998w lNd998wRJCQt1110 = mY3jR.rJCQt16();
            sFMiYa2.uYRSwDm();
            sFMiYa3 = sFMiYa2;
            androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt1110, jqavh19, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
            jqavh4 = jqavh19;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if ((i11 & 4) != 0) {
                    zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                    i12 &= -897;
                }
                if (i18 != 0) {
                    num3 = null;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                }
                if (i13 != 0) {
                    num4 = null;
                }
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    sFMiYa2 = sFMiYaMK94T;
                    num5 = num3;
                    zTkvew5 = zTkvew3EszJ2B0a;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    zTkvew5 = zTkvew3EszJ2B0a;
                    jqavh3 = jqavh2;
                    num5 = num3;
                }
            } else {
                if ((i11 & 4) != 0) {
                    zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                    i12 &= -897;
                }
                if (i18 != 0) {
                    num3 = null;
                }
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                    zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                }
                if (i13 != 0) {
                    num4 = null;
                }
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    sFMiYa2 = sFMiYaMK94T;
                    num5 = num3;
                    zTkvew5 = zTkvew3EszJ2B0a;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    zTkvew5 = zTkvew3EszJ2B0a;
                    jqavh3 = jqavh2;
                    num5 = num3;
                }
            }
            sFMiYa2.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2090500946, i12, -1, "net.one97.paytm.passbook.common.compose.FormattedAmountText (TransactionItemCompose.kt:585)");
            }
            listSplit$default = StringsKt.split$default((CharSequence) strValue, new String[]{delimiter}, false, 0, 6, (Object) null);
            if (listSplit$default.isEmpty()) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final Integer num112 = num4;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.B7jyquGm
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ArqY6z.sMxPLer(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num112, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            num6 = num4;
            sFMiYa2.rJCQt16(665670807);
            mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub1111 = zTkvew3ELbhX59K.yxejkub();
            androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN1111 = zTkvew3ELbhX59K.q1ORKN();
            long jUYRSwDm1111 = zTkvew3ELbhX59K.uYRSwDm();
            androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt11116 = zTkvew3ELbhX59K.rJCQt16();
            if (num5 == null) {
                aNa7XERjljd6i = null;
            } else {
                aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(num5.intValue(), sFMiYa2, 0));
            }
            if (aNa7XERjljd6i == null) {
                jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
            } else {
                jSMxPLer = aNa7XERjljd6i.sMxPLer();
            }
            iMTWLV = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer, jUYRSwDm1111, zKBAdRJCQt11116, iMpOqqnYxejkub1111, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN1111, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
            mY3jR.zPJpxWz((String) listSplit$default.get(0));
            Unit unit16 = Unit.INSTANCE;
            mY3jR.uTIfLNK0(iMTWLV);
            sFMiYa2.rJCQt16(665685309);
            if (listSplit$default.size() > 1) {
                androidx.compose.ui.text.font.IMpOqqn iMpOqqnYxejkub1112 = zTkvew5.yxejkub();
                androidx.compose.ui.text.font.VI3TfJlk vI3TfJlkQ1ORKN1112 = zTkvew5.q1ORKN();
                long jUYRSwDm1112 = zTkvew5.uYRSwDm();
                androidx.compose.ui.text.font.ZKBAd zKBAdRJCQt11117 = zTkvew5.rJCQt16();
                if (num6 != null) {
                }
                if (aNa7XERjljd6i2 == null) {
                    jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYa2, 0);
                } else {
                    jSMxPLer2 = aNa7XERjljd6i2.sMxPLer();
                }
                iMTWLV2 = mY3jR.mTWLV(new androidx.compose.ui.text.EY5bX(jSMxPLer2, jUYRSwDm1112, zKBAdRJCQt11117, iMpOqqnYxejkub1112, (androidx.compose.ui.text.font.PGzD6265) null, vI3TfJlkQ1ORKN1112, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65488, (DefaultConstructorMarker) null));
                mY3jR.zPJpxWz(delimiter + listSplit$default.get(1));
                mY3jR.uTIfLNK0(iMTWLV2);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh110 = jqavh3;
            androidx.compose.ui.text.LNd998w lNd998wRJCQt1111 = mY3jR.rJCQt16();
            sFMiYa2.uYRSwDm();
            sFMiYa3 = sFMiYa2;
            androidx.compose.material3.IvVqPzQ.eLbhX59K(lNd998wRJCQt1111, jqavh110, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, null, sFMiYa3, (i12 >> 15) & 112, 0, 262140);
            jqavh4 = jqavh110;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo2 = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Wl27nX2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ArqY6z.c1pvtY(strValue, delimiter, zTkvew3ELbhX59K, num5, zTkvew5, num6, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit bzHsCEa(PaymentHistoryTransactionItems paymentHistoryTransactionItems, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        rrOpSI(paymentHistoryTransactionItems, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY(String str, String str2, androidx.compose.ui.text.ZTkvew3 zTkvew3, Integer num, androidx.compose.ui.text.ZTkvew3 zTkvew4, Integer num2, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        bsO5Vo(str, str2, zTkvew3, num, zTkvew4, num2, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit ceTXybVl(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit d3penA(PaymentHistoryTransactionItems paymentHistoryTransactionItems, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        z3luKc(paymentHistoryTransactionItems, vVpVRy, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x010d  */
    /* JADX WARN: Code duplicated, block: B:69:0x010f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0115  */
    /* JADX WARN: Code duplicated, block: B:73:0x0117  */
    /* JADX WARN: Code duplicated, block: B:76:0x011f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0128  */
    /* JADX WARN: Code duplicated, block: B:81:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void eImdmIyv(final String str, final int i10, final androidx.compose.foundation.interaction.VVpVRy vVpVRy, final Function2 function2, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z10;
        int i14;
        boolean z11;
        boolean z12;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2106812579);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(vVpVRy) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i15 = i12 & 16;
        if (i15 == 0) {
            if ((i11 & 24576) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i13 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2106812579, i13, -1, "net.one97.paytm.passbook.common.compose.RevampTagChip (TransactionItemCompose.kt:437)");
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).ivfTYNl();
                long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
                int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                float f10 = 24;
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavh3, fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_edit_tag, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-1130169261);
                if ((i13 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i14 = i13 & 14;
                if (i14 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z10 | z11 | ((i13 & 112) == 32);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.common.compose.EfnyevO
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.mK94T(function2, str, i10);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K, vVpVRy, null, false, strAXYSYCVY, null, (Function0) objSgXstV, 20, null), fxz8mb.GU39Hcg.qLLw0g(8), fxz8mb.GU39Hcg.qLLw0g(2)), "net.one97.paytm:id/txn-tag-chip"), jZDWsfFRp, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY, false, 1, 0, null, zTkvew3IvfTYNl, sFMiYa2, i14, 3120, 55288);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.FOuNY
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ArqY6z.eTQUrp(str, i10, vVpVRy, function2, jqavh4, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 24576;
        jqavh2 = jqavh;
        if ((i13 & 9363) == 9362) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2106812579, i13, -1, "net.one97.paytm.passbook.common.compose.RevampTagChip (TransactionItemCompose.kt:437)");
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).ivfTYNl();
            long jZDWsfFRp2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
            int iAXYSYCVY2 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            float f11 = 24;
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavh3, fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_edit_tag, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(-1130169261);
            if ((i13 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            i14 = i13 & 14;
            if (i14 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z10 | z11 | ((i13 & 112) == 32);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.common.compose.EfnyevO
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.mK94T(function2, str, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.common.compose.EfnyevO
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.mK94T(function2, str, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K2, vVpVRy, null, false, strAXYSYCVY2, null, (Function0) objSgXstV, 20, null), fxz8mb.GU39Hcg.qLLw0g(8), fxz8mb.GU39Hcg.qLLw0g(2)), "net.one97.paytm:id/txn-tag-chip"), jZDWsfFRp2, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY2, false, 1, 0, null, zTkvew3IvfTYNl2, sFMiYa2, i14, 3120, 55288);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2106812579, i13, -1, "net.one97.paytm.passbook.common.compose.RevampTagChip (TransactionItemCompose.kt:437)");
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).ivfTYNl();
            long jZDWsfFRp3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0);
            int iAXYSYCVY3 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            float f12 = 24;
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavh3, fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12)));
            String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_edit_tag, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(-1130169261);
            if ((i13 & 7168) == 2048) {
                z10 = true;
            } else {
                z10 = false;
            }
            i14 = i13 & 14;
            if (i14 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z10 | z11 | ((i13 & 112) == 32);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.common.compose.EfnyevO
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.mK94T(function2, str, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.common.compose.EfnyevO
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.mK94T(function2, str, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K3, vVpVRy, null, false, strAXYSYCVY3, null, (Function0) objSgXstV, 20, null), fxz8mb.GU39Hcg.qLLw0g(8), fxz8mb.GU39Hcg.qLLw0g(2)), "net.one97.paytm:id/txn-tag-chip"), jZDWsfFRp3, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY3, false, 1, 0, null, zTkvew3IvfTYNl3, sFMiYa2, i14, 3120, 55288);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.FOuNY
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ArqY6z.eTQUrp(str, i10, vVpVRy, function2, jqavh4, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eTQUrp(String str, int i10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function2 function2, androidx.compose.ui.JQAVH jqavh, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        eImdmIyv(str, i10, vVpVRy, function2, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final void f4bPf(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1995313238);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1995313238, i11, -1, "net.one97.paytm.passbook.common.compose.TransactionDateText (TransactionItemCompose.kt:382)");
            }
            if (StringsKt.isBlank(str)) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.C7hy1o
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ArqY6z.myMyVU(str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), "net.one97.paytm:id/txn-date"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYa2, (i11 & 14) | 48, 0, 65528);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.MNBnd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ArqY6z.sgXstV(str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit fIz14cTt(PaymentHistoryTransactionItems paymentHistoryTransactionItems, int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, androidx.compose.ui.graphics.ANa7XE aNa7XE, Function0 function0, Function2 function2, androidx.compose.ui.JQAVH jqavh, int i11, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        ydGaB1bU(paymentHistoryTransactionItems, i10, z10, z11, z12, z13, z14, z15, aNa7XE, function0, function2, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i12), i13);
        return Unit.INSTANCE;
    }

    public static final Unit fk0tr(PaymentHistoryTransactionItems paymentHistoryTransactionItems, int i10, String str, boolean z10, boolean z11, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function2 function2, Function0 function0, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        nyeBEo(paymentHistoryTransactionItems, i10, str, z10, z11, vVpVRy, function2, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit gA0EO(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.iQPti(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit gOqrBax(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final Unit hOK23P5(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final Unit jdF33N(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit m7KrVcu(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit mK94T(Function2 function2, String str, int i10) {
        if (function2 != null) {
            function2.invoke(str, Integer.valueOf(i10));
        }
        return Unit.INSTANCE;
    }

    public static final Unit myMyVU(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        f4bPf(str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x00fa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static final void nyeBEo(final PaymentHistoryTransactionItems paymentHistoryTransactionItems, final int i10, final String str, final boolean z10, final boolean z11, final androidx.compose.foundation.interaction.VVpVRy vVpVRy, final Function2 function2, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        int i13;
        Function2 function3;
        String name;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i14;
        ?? r10;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        String txnTag;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-919775266);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(paymentHistoryTransactionItems) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 = i10;
            i12 |= sFMiYaMK94T.n84TFkA9(i13) ? 32 : 16;
        } else {
            i13 = i10;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(vVpVRy) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            function3 = function2;
            i12 |= sFMiYaMK94T.aNB31q(function3) ? 1048576 : 524288;
        } else {
            function3 = function2;
        }
        if ((12582912 & i11) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 8388608 : 4194304;
        }
        if ((4793491 & i12) == 4793490 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-919775266, i12, -1, "net.one97.paytm.passbook.common.compose.RevampTransactionBody (TransactionItemCompose.kt:263)");
            }
            final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, 0);
            Mg.Jg4Z0Io9 uthLocal = paymentHistoryTransactionItems.getUthLocal();
            String strRjljd6i = uthLocal != null ? uthLocal.rjljd6i() : null;
            if (strRjljd6i == null || strRjljd6i.length() == 0) {
                SecondPartyInfo secondPartyInfo = paymentHistoryTransactionItems.getSecondPartyInfo();
                if (secondPartyInfo != null) {
                    name = secondPartyInfo.getName();
                } else {
                    name = null;
                }
            } else {
                Mg.Jg4Z0Io9 uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
                if (uthLocal2 != null) {
                    name = uthLocal2.rjljd6i();
                } else {
                    name = null;
                }
            }
            String str2 = (!z10 || (txnTag = paymentHistoryTransactionItems.getTxnTag()) == null || StringsKt.isBlank(txnTag)) ? null : txnTag;
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl = n1vNRFSd.ivfTYNl();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bIvfTYNl, mY3jR4.q1ORKN(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            int i15 = i12;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR3, 1.0f, false, 2, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 11, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-narration");
            if (name == null) {
                name = "";
            }
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(name, jqavhEszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), sFMiYaMK94T, 48, 0, 65528);
            sFMiYaMK94T.rJCQt16(-664656103);
            boolean zANB31q = sFMiYaMK94T.aNB31q(context);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.OTtpwH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ArqY6z.wtGiK9b(context, (String) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            int i16 = i15 & 14;
            z3luKc(paymentHistoryTransactionItems, vVpVRy, (Function1) objSgXstV, sFMiYaMK94T, ((i15 >> 12) & 112) | i16);
            f4bPf(str, sFMiYaMK94T, (i15 >> 6) & 14);
            sFMiYaMK94T.rJCQt16(-664651334);
            if (str2 == null) {
                mY3jR = mY3jR3;
                r10 = 0;
                i14 = 8388608;
            } else {
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null);
                mY3jR = mY3jR3;
                int i17 = i15 >> 9;
                i14 = 8388608;
                r10 = 0;
                eImdmIyv(str2, i13, vVpVRy, function3, jqavhUYRSwDm2, sFMiYaMK94T, (i15 & 112) | 24576 | (i17 & 896) | (i17 & 7168), 0);
                Unit unit = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.zPJpxWz(), sFMiYaMK94T, 48);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
            Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            if (z11) {
                sFMiYaMK94T.rJCQt16(871066511);
                Boolean maskAmount = paymentHistoryTransactionItems.getMaskAmount();
                if (maskAmount == null || !maskAmount.booleanValue()) {
                    maskAmount = null;
                }
                if (maskAmount == null) {
                    sFMiYaMK94T = sFMiYaMK94T;
                    mY3jR2 = mY3jR;
                } else {
                    String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.passbook_view_amount, sFMiYaMK94T, r10);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
                    long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryStrong, sFMiYaMK94T, r10);
                    String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_show_amount, sFMiYaMK94T, r10);
                    sFMiYaMK94T.rJCQt16(-1973756321);
                    ?? r13 = (i15 & 29360128) == i14 ? 1 : r10;
                    Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (r13 != 0 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.QeEV5ji
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.jdF33N(function0);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    mY3jR2 = mY3jR;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(mY3jR2, vVpVRy, null, false, strAXYSYCVY3, null, (Function0) objSgXstV2, 20, null);
                    sFMiYaMK94T.rJCQt16(-1973752264);
                    boolean zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                    Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.S104V
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ArqY6z.gA0EO(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY2, S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY, r10, (Function1) objSgXstV3, 1, null), "net.one97.paytm:id/mask-amt-cta"), jZDWsfFRp, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj, sFMiYaMK94T, 0, 0, 65528);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit2 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T = sFMiYaMK94T;
                mY3jR2 = mY3jR;
                sFMiYaMK94T.rJCQt16(872054481);
                Mg.Jg4Z0Io9 uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
                String strDUI84 = uthLocal3 != null ? uthLocal3.dUI84() : null;
                if (strDUI84 != null) {
                    androidx.compose.ui.text.ZTkvew3 zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
                    Mg.Jg4Z0Io9 uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
                    Integer numRJCQt16 = uthLocal4 != null ? uthLocal4.rJCQt16() : null;
                    androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    Mg.Jg4Z0Io9 uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
                    bsO5Vo(strDUI84, ".", zTkvew3ELbhX59K, numRJCQt16, zTkvew3EszJ2B0a, uthLocal5 != null ? uthLocal5.rJCQt16() : null, S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/txn-amt"), sFMiYaMK94T, 1572912, 0);
                    Unit unit3 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
            }
            rrOpSI(paymentHistoryTransactionItems, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), sFMiYaMK94T, i16 | 48, r10);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.Xad7syi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ArqY6z.fk0tr(paymentHistoryTransactionItems, i10, str, z10, z11, vVpVRy, function2, function0, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0584  */
    /* JADX WARN: Code duplicated, block: B:174:0x0589  */
    /* JADX WARN: Code duplicated, block: B:176:0x058d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0593  */
    /* JADX WARN: Code duplicated, block: B:179:0x0598  */
    /* JADX WARN: Code duplicated, block: B:181:0x059c  */
    /* JADX WARN: Code duplicated, block: B:183:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:184:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:187:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:188:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:191:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:192:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:195:0x05de  */
    /* JADX WARN: Code duplicated, block: B:196:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:199:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:200:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:203:0x0607  */
    /* JADX WARN: Code duplicated, block: B:204:0x060e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0663  */
    /* JADX WARN: Code duplicated, block: B:208:0x0668  */
    /* JADX WARN: Code duplicated, block: B:211:0x066d  */
    /* JADX WARN: Code duplicated, block: B:213:0x0677  */
    /* JADX WARN: Code duplicated, block: B:214:0x067c  */
    /* JADX WARN: Code duplicated, block: B:218:0x0687  */
    /* JADX WARN: Code duplicated, block: B:221:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:224:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:227:0x06db  */
    /* JADX WARN: Code duplicated, block: B:231:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:233:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x0100  */
    /* JADX WARN: Code duplicated, block: B:56:0x0105  */
    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    public static final void rrOpSI(final PaymentHistoryTransactionItems paymentHistoryTransactionItems, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        float f10;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Mg.Jg4Z0Io9 uthLocal;
        String strAXYSYCVY;
        String strOyaOvpOs;
        androidx.compose.ui.JQAVH jqavh4;
        Mg.Jg4Z0Io9 uthLocal2;
        Integer numUTIfLNK0;
        Mg.Jg4Z0Io9 uthLocal3;
        Integer numYxejkub;
        Mg.Jg4Z0Io9 uthLocal4;
        Integer numUTIfLNK1;
        String strAXYSYCVY2;
        String str;
        Mg.Jg4Z0Io9 uthLocal5;
        Integer numYxejkub2;
        androidx.compose.ui.graphics.ANa7XE aNa7XERjljd6i;
        long jSMxPLer;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        Mg.Jg4Z0Io9 uthLocal6;
        Integer numUYRSwDm;
        Mg.Jg4Z0Io9 uthLocal7;
        Integer numUTIfLNK2;
        String strAXYSYCVY3;
        String strJAM6dcNA;
        String strJAM6dcNA2;
        String strOyaOvpOs2;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(587222604);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(paymentHistoryTransactionItems) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = 2 & i11;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(587222604, i12, -1, "net.one97.paytm.passbook.common.compose.UserInstrumentOrStatusRow (TransactionItemCompose.kt:467)");
                }
                if (net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.osx7Pl0E()) {
                    f10 = 11;
                } else {
                    f10 = 16;
                }
                float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                uthLocal = paymentHistoryTransactionItems.getUthLocal();
                strAXYSYCVY = null;
                if (uthLocal != null) {
                    strOyaOvpOs = uthLocal.oyaOvpOs();
                } else {
                    strOyaOvpOs = null;
                }
                String str2 = "";
                if (strOyaOvpOs != null || strOyaOvpOs.length() == 0) {
                    jqavh4 = jqavh3;
                    uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
                    if (uthLocal2 != null) {
                        numUTIfLNK0 = uthLocal2.uTIfLNK0();
                    } else {
                        numUTIfLNK0 = null;
                    }
                    if (numUTIfLNK0 == null) {
                        sFMiYaMK94T.rJCQt16(2035363395);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal3 != null) {
                            numYxejkub = uthLocal3.yxejkub();
                        } else {
                            numYxejkub = null;
                        }
                        if (numYxejkub != null) {
                            sFMiYaMK94T.rJCQt16(-627109599);
                            uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal4 != null) {
                                numUTIfLNK1 = uthLocal4.uTIfLNK0();
                            } else {
                                numUTIfLNK1 = null;
                            }
                            sFMiYaMK94T.rJCQt16(-627108199);
                            if (numUTIfLNK1 == null) {
                                strAXYSYCVY2 = null;
                            } else {
                                strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(numUTIfLNK1.intValue(), sFMiYaMK94T, 0);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (strAXYSYCVY2 == null) {
                                str = "";
                            } else {
                                str = strAXYSYCVY2;
                            }
                            androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
                            uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal5 != null) {
                                numYxejkub2 = uthLocal5.yxejkub();
                            } else {
                                numYxejkub2 = null;
                            }
                            sFMiYaMK94T.rJCQt16(-627103107);
                            if (numYxejkub2 == null) {
                                aNa7XERjljd6i = null;
                            } else {
                                aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(numYxejkub2.intValue(), sFMiYaMK94T, 0));
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-627104248);
                            if (aNa7XERjljd6i == null) {
                                jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0);
                            } else {
                                jSMxPLer = aNa7XERjljd6i.sMxPLer();
                            }
                            sFMiYaMK94T.uYRSwDm();
                            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 11, null), "net.one97.paytm:id/txn-status-text"), jSMxPLer, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj, sFMiYaMK94T, 48, 0, 65528);
                            sFMiYaMK94T = sFMiYaMK94T;
                            uthLocal6 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal6 != null) {
                                numUYRSwDm = uthLocal6.uYRSwDm();
                            } else {
                                numUYRSwDm = null;
                            }
                            if (numUYRSwDm != null) {
                                int iIntValue = numUYRSwDm.intValue();
                                uthLocal7 = paymentHistoryTransactionItems.getUthLocal();
                                if (uthLocal7 != null) {
                                    numUTIfLNK2 = uthLocal7.uTIfLNK0();
                                } else {
                                    numUTIfLNK2 = null;
                                }
                                sFMiYaMK94T.rJCQt16(-627092411);
                                strAXYSYCVY = numUTIfLNK2 != null ? yse280u.JQAVH.aXYSYCVY(numUTIfLNK2.intValue(), sFMiYaMK94T, 0) : null;
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/txn-status-img");
                                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(iIntValue, sFMiYaMK94T, 0);
                                sFMiYaMK94T.rJCQt16(-627082858);
                                if (strAXYSYCVY == null) {
                                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_status_icon, sFMiYaMK94T, 0);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, jqavhEszJ2B0a, null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                                Unit unit = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(2035363395);
                            sFMiYaMK94T.uYRSwDm();
                        }
                    }
                } else {
                    sFMiYaMK94T.rJCQt16(-627241757);
                    Mg.Jg4Z0Io9 uthLocal8 = paymentHistoryTransactionItems.getUthLocal();
                    if (uthLocal8 != null && (strOyaOvpOs2 = uthLocal8.oyaOvpOs()) != null) {
                        str2 = strOyaOvpOs2;
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
                    Mg.Jg4Z0Io9 uthLocal9 = paymentHistoryTransactionItems.getUthLocal();
                    Integer numYxejkub3 = uthLocal9 != null ? uthLocal9.yxejkub() : null;
                    sFMiYaMK94T.rJCQt16(-627238947);
                    androidx.compose.ui.graphics.ANa7XE aNa7XERjljd6i2 = numYxejkub3 == null ? null : androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(numYxejkub3.intValue(), sFMiYaMK94T, 0));
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-627240088);
                    long jZDWsfFRp = aNa7XERjljd6i2 == null ? net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0) : aNa7XERjljd6i2.sMxPLer();
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    float f11 = 4;
                    jqavh4 = jqavh3;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 11, null), "net.one97.paytm:id/txn-ins-text"), jZDWsfFRp, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj2, sFMiYaMK94T, 48, 0, 65528);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Mg.Jg4Z0Io9 uthLocal10 = paymentHistoryTransactionItems.getUthLocal();
                    List listRtsRj = uthLocal10 != null ? uthLocal10.rtsRj() : null;
                    if (listRtsRj != null) {
                        if (listRtsRj.size() == 1) {
                            sFMiYaMK94T.rJCQt16(-2017855210);
                            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = mY3jR2.ivfTYNl();
                            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(16)), ((Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0())).n84TFkA9(), r11p5ikb.GU39Hcg.oZ7qYn());
                            sFMiYaMK94T.rJCQt16(-480721120);
                            Object objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.common.compose.XaeRKn
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ArqY6z.hOK23P5((androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhELbhX59K, (Function1) objSgXstV);
                            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
                            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fQLLw0g), "net.one97.paytm:id/txn-ins-logo");
                            androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                            String str3 = (String) listRtsRj.get(0);
                            Mg.Jg4Z0Io9 uthLocal11 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal11 != null && (strJAM6dcNA2 = uthLocal11.jAM6dcNA()) != null && !StringsKt.isBlank(strJAM6dcNA2)) {
                                strAXYSYCVY = strJAM6dcNA2;
                            }
                            sFMiYaMK94T.rJCQt16(1635516190);
                            if (strAXYSYCVY == null) {
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_payment_method_icon, sFMiYaMK94T, 0);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            hicDZW.oZ7qYn(str3, null, null, strAXYSYCVY, jqavhEszJ2B0a3, null, null, null, lx1jIIvfTYNl, 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                            sFMiYaMK94T = sFMiYaMK94T;
                            sFMiYaMK94T.dUI84();
                            sFMiYaMK94T.uYRSwDm();
                        } else if (listRtsRj.size() > 1) {
                            sFMiYaMK94T.rJCQt16(-2016695841);
                            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl2 = mY3jR2.ivfTYNl();
                            float f12 = 16;
                            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 11, null), fxz8mb.GU39Hcg.qLLw0g(f12)), ((Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0())).n84TFkA9(), r11p5ikb.GU39Hcg.oZ7qYn());
                            sFMiYaMK94T.rJCQt16(-480678112);
                            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                            androidx.compose.runtime.SFMiYa.MY3jR mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                            if (objSgXstV2 == mY3jR5.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.F2eIDhA8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ArqY6z.yiLiUsMh((androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhELbhX59K2, (Function1) objSgXstV2);
                            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl2, false);
                            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
                            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                            com.paytm.utility.imagelib.compose.HicDZW hicDZW2 = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fQLLw0g), "net.one97.paytm:id/txn-ins-logo-1");
                            androidx.compose.ui.layout.Lx1jI.MY3jR mY3jR6 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a;
                            androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl2 = mY3jR6.ivfTYNl();
                            String str4 = (String) listRtsRj.get(0);
                            Mg.Jg4Z0Io9 uthLocal12 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal12 == null || (strAXYSYCVY3 = uthLocal12.jAM6dcNA()) == null || StringsKt.isBlank(strAXYSYCVY3)) {
                                strAXYSYCVY3 = null;
                            }
                            sFMiYaMK94T.rJCQt16(1635559262);
                            if (strAXYSYCVY3 == null) {
                                strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_payment_method_icon, sFMiYaMK94T, 0);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i14 = com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY;
                            List list = listRtsRj;
                            hicDZW2.oZ7qYn(str4, null, null, strAXYSYCVY3, jqavhEszJ2B0a5, null, null, null, lx1jIIvfTYNl2, 0.0f, null, null, sFMiYaMK94T, 100663296, i14 << 6, 3814);
                            sFMiYaMK94T.dUI84();
                            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl3 = mY3jR2.ivfTYNl();
                            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), ((Wc.MY3jR) sFMiYaMK94T.gA0EO(Xc.XbU7b.uTIfLNK0())).n84TFkA9(), r11p5ikb.GU39Hcg.oZ7qYn());
                            sFMiYaMK94T.rJCQt16(-480643392);
                            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == mY3jR5.eszJ2B0a()) {
                                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.CadWAic
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ArqY6z.gOqrBax((androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhELbhX59K3, (Function1) objSgXstV3);
                            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl3, false);
                            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
                            Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                            Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fQLLw0g), "net.one97.paytm:id/txn-ins-logo-2");
                            androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl3 = mY3jR6.ivfTYNl();
                            String str5 = (String) list.get(1);
                            Mg.Jg4Z0Io9 uthLocal13 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal13 != null && (strJAM6dcNA = uthLocal13.jAM6dcNA()) != null && !StringsKt.isBlank(strJAM6dcNA)) {
                                strAXYSYCVY = strJAM6dcNA;
                            }
                            sFMiYaMK94T.rJCQt16(1635593982);
                            if (strAXYSYCVY == null) {
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_payment_method_icon, sFMiYaMK94T, 0);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            hicDZW2.oZ7qYn(str5, null, null, strAXYSYCVY, jqavhEszJ2B0a7, null, null, null, lx1jIIvfTYNl3, 0.0f, null, null, sFMiYaMK94T, 100663296, i14 << 6, 3814);
                            sFMiYaMK94T = sFMiYaMK94T;
                            sFMiYaMK94T.dUI84();
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-2014384636);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh4;
            } else {
                sFMiYaMK94T.qLLw0g();
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.MkXy0K3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ArqY6z.bzHsCEa(paymentHistoryTransactionItems, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i12 & 19) == 18) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(587222604, i12, -1, "net.one97.paytm.passbook.common.compose.UserInstrumentOrStatusRow (TransactionItemCompose.kt:467)");
            }
            if (net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.osx7Pl0E()) {
                f10 = 11;
            } else {
                f10 = 16;
            }
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f10);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR7.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR8.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR8.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR8.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            uthLocal = paymentHistoryTransactionItems.getUthLocal();
            strAXYSYCVY = null;
            if (uthLocal != null) {
                strOyaOvpOs = uthLocal.oyaOvpOs();
            } else {
                strOyaOvpOs = null;
            }
            String str6 = "";
            if (strOyaOvpOs != null) {
                jqavh4 = jqavh3;
                uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
                if (uthLocal2 != null) {
                    numUTIfLNK0 = uthLocal2.uTIfLNK0();
                } else {
                    numUTIfLNK0 = null;
                }
                if (numUTIfLNK0 == null) {
                    sFMiYaMK94T.rJCQt16(2035363395);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
                    if (uthLocal3 != null) {
                        numYxejkub = uthLocal3.yxejkub();
                    } else {
                        numYxejkub = null;
                    }
                    if (numYxejkub != null) {
                        sFMiYaMK94T.rJCQt16(-627109599);
                        uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal4 != null) {
                            numUTIfLNK1 = uthLocal4.uTIfLNK0();
                        } else {
                            numUTIfLNK1 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-627108199);
                        if (numUTIfLNK1 == null) {
                            strAXYSYCVY2 = null;
                        } else {
                            strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(numUTIfLNK1.intValue(), sFMiYaMK94T, 0);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (strAXYSYCVY2 == null) {
                            str = "";
                        } else {
                            str = strAXYSYCVY2;
                        }
                        androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
                        uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal5 != null) {
                            numYxejkub2 = uthLocal5.yxejkub();
                        } else {
                            numYxejkub2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-627103107);
                        if (numYxejkub2 == null) {
                            aNa7XERjljd6i = null;
                        } else {
                            aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(numYxejkub2.intValue(), sFMiYaMK94T, 0));
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-627104248);
                        if (aNa7XERjljd6i == null) {
                            jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer = aNa7XERjljd6i.sMxPLer();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 11, null), "net.one97.paytm:id/txn-status-text"), jSMxPLer, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj3, sFMiYaMK94T, 48, 0, 65528);
                        sFMiYaMK94T = sFMiYaMK94T;
                        uthLocal6 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal6 != null) {
                            numUYRSwDm = uthLocal6.uYRSwDm();
                        } else {
                            numUYRSwDm = null;
                        }
                        if (numUYRSwDm != null) {
                            int iIntValue2 = numUYRSwDm.intValue();
                            uthLocal7 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal7 != null) {
                                numUTIfLNK2 = uthLocal7.uTIfLNK0();
                            } else {
                                numUTIfLNK2 = null;
                            }
                            sFMiYaMK94T.rJCQt16(-627092411);
                            if (numUTIfLNK2 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/txn-status-img");
                            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(iIntValue2, sFMiYaMK94T, 0);
                            sFMiYaMK94T.rJCQt16(-627082858);
                            if (strAXYSYCVY == null) {
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_status_icon, sFMiYaMK94T, 0);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, strAXYSYCVY, jqavhEszJ2B0a8, null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit3 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(2035363395);
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
            } else {
                jqavh4 = jqavh3;
                uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
                if (uthLocal2 != null) {
                    numUTIfLNK0 = uthLocal2.uTIfLNK0();
                } else {
                    numUTIfLNK0 = null;
                }
                if (numUTIfLNK0 == null) {
                    sFMiYaMK94T.rJCQt16(2035363395);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
                    if (uthLocal3 != null) {
                        numYxejkub = uthLocal3.yxejkub();
                    } else {
                        numYxejkub = null;
                    }
                    if (numYxejkub != null) {
                        sFMiYaMK94T.rJCQt16(-627109599);
                        uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal4 != null) {
                            numUTIfLNK1 = uthLocal4.uTIfLNK0();
                        } else {
                            numUTIfLNK1 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-627108199);
                        if (numUTIfLNK1 == null) {
                            strAXYSYCVY2 = null;
                        } else {
                            strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(numUTIfLNK1.intValue(), sFMiYaMK94T, 0);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (strAXYSYCVY2 == null) {
                            str = "";
                        } else {
                            str = strAXYSYCVY2;
                        }
                        androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj4 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
                        uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal5 != null) {
                            numYxejkub2 = uthLocal5.yxejkub();
                        } else {
                            numYxejkub2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-627103107);
                        if (numYxejkub2 == null) {
                            aNa7XERjljd6i = null;
                        } else {
                            aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(numYxejkub2.intValue(), sFMiYaMK94T, 0));
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-627104248);
                        if (aNa7XERjljd6i == null) {
                            jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer = aNa7XERjljd6i.sMxPLer();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 11, null), "net.one97.paytm:id/txn-status-text"), jSMxPLer, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj4, sFMiYaMK94T, 48, 0, 65528);
                        sFMiYaMK94T = sFMiYaMK94T;
                        uthLocal6 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal6 != null) {
                            numUYRSwDm = uthLocal6.uYRSwDm();
                        } else {
                            numUYRSwDm = null;
                        }
                        if (numUYRSwDm != null) {
                            int iIntValue3 = numUYRSwDm.intValue();
                            uthLocal7 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal7 != null) {
                                numUTIfLNK2 = uthLocal7.uTIfLNK0();
                            } else {
                                numUTIfLNK2 = null;
                            }
                            sFMiYaMK94T.rJCQt16(-627092411);
                            if (numUTIfLNK2 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a9 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/txn-status-img");
                            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(iIntValue3, sFMiYaMK94T, 0);
                            sFMiYaMK94T.rJCQt16(-627082858);
                            if (strAXYSYCVY == null) {
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_status_icon, sFMiYaMK94T, 0);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, strAXYSYCVY, jqavhEszJ2B0a9, null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit4 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(2035363395);
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh4;
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(587222604, i12, -1, "net.one97.paytm.passbook.common.compose.UserInstrumentOrStatusRow (TransactionItemCompose.kt:467)");
            }
            if (net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.osx7Pl0E()) {
                f10 = 11;
            } else {
                f10 = 16;
            }
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(f10);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR9.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR10.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR10.dUI84());
            function2AXYSYCVY = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR10.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            uthLocal = paymentHistoryTransactionItems.getUthLocal();
            strAXYSYCVY = null;
            if (uthLocal != null) {
                strOyaOvpOs = uthLocal.oyaOvpOs();
            } else {
                strOyaOvpOs = null;
            }
            String str7 = "";
            if (strOyaOvpOs != null) {
                jqavh4 = jqavh3;
                uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
                if (uthLocal2 != null) {
                    numUTIfLNK0 = uthLocal2.uTIfLNK0();
                } else {
                    numUTIfLNK0 = null;
                }
                if (numUTIfLNK0 == null) {
                    sFMiYaMK94T.rJCQt16(2035363395);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
                    if (uthLocal3 != null) {
                        numYxejkub = uthLocal3.yxejkub();
                    } else {
                        numYxejkub = null;
                    }
                    if (numYxejkub != null) {
                        sFMiYaMK94T.rJCQt16(-627109599);
                        uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal4 != null) {
                            numUTIfLNK1 = uthLocal4.uTIfLNK0();
                        } else {
                            numUTIfLNK1 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-627108199);
                        if (numUTIfLNK1 == null) {
                            strAXYSYCVY2 = null;
                        } else {
                            strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(numUTIfLNK1.intValue(), sFMiYaMK94T, 0);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (strAXYSYCVY2 == null) {
                            str = "";
                        } else {
                            str = strAXYSYCVY2;
                        }
                        androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj5 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
                        uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal5 != null) {
                            numYxejkub2 = uthLocal5.yxejkub();
                        } else {
                            numYxejkub2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-627103107);
                        if (numYxejkub2 == null) {
                            aNa7XERjljd6i = null;
                        } else {
                            aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(numYxejkub2.intValue(), sFMiYaMK94T, 0));
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-627104248);
                        if (aNa7XERjljd6i == null) {
                            jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer = aNa7XERjljd6i.sMxPLer();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 11, null), "net.one97.paytm:id/txn-status-text"), jSMxPLer, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj5, sFMiYaMK94T, 48, 0, 65528);
                        sFMiYaMK94T = sFMiYaMK94T;
                        uthLocal6 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal6 != null) {
                            numUYRSwDm = uthLocal6.uYRSwDm();
                        } else {
                            numUYRSwDm = null;
                        }
                        if (numUYRSwDm != null) {
                            int iIntValue4 = numUYRSwDm.intValue();
                            uthLocal7 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal7 != null) {
                                numUTIfLNK2 = uthLocal7.uTIfLNK0();
                            } else {
                                numUTIfLNK2 = null;
                            }
                            sFMiYaMK94T.rJCQt16(-627092411);
                            if (numUTIfLNK2 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a10 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/txn-status-img");
                            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K4 = yse280u.N1vNRFSd.eLbhX59K(iIntValue4, sFMiYaMK94T, 0);
                            sFMiYaMK94T.rJCQt16(-627082858);
                            if (strAXYSYCVY == null) {
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_status_icon, sFMiYaMK94T, 0);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K4, strAXYSYCVY, jqavhEszJ2B0a10, null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit5 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(2035363395);
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
            } else {
                jqavh4 = jqavh3;
                uthLocal2 = paymentHistoryTransactionItems.getUthLocal();
                if (uthLocal2 != null) {
                    numUTIfLNK0 = uthLocal2.uTIfLNK0();
                } else {
                    numUTIfLNK0 = null;
                }
                if (numUTIfLNK0 == null) {
                    sFMiYaMK94T.rJCQt16(2035363395);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    uthLocal3 = paymentHistoryTransactionItems.getUthLocal();
                    if (uthLocal3 != null) {
                        numYxejkub = uthLocal3.yxejkub();
                    } else {
                        numYxejkub = null;
                    }
                    if (numYxejkub != null) {
                        sFMiYaMK94T.rJCQt16(-627109599);
                        uthLocal4 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal4 != null) {
                            numUTIfLNK1 = uthLocal4.uTIfLNK0();
                        } else {
                            numUTIfLNK1 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-627108199);
                        if (numUTIfLNK1 == null) {
                            strAXYSYCVY2 = null;
                        } else {
                            strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(numUTIfLNK1.intValue(), sFMiYaMK94T, 0);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (strAXYSYCVY2 == null) {
                            str = "";
                        } else {
                            str = strAXYSYCVY2;
                        }
                        androidx.compose.ui.text.ZTkvew3 zTkvew3RtsRj6 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj();
                        uthLocal5 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal5 != null) {
                            numYxejkub2 = uthLocal5.yxejkub();
                        } else {
                            numYxejkub2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-627103107);
                        if (numYxejkub2 == null) {
                            aNa7XERjljd6i = null;
                        } else {
                            aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(numYxejkub2.intValue(), sFMiYaMK94T, 0));
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-627104248);
                        if (aNa7XERjljd6i == null) {
                            jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer = aNa7XERjljd6i.sMxPLer();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 11, null), "net.one97.paytm:id/txn-status-text"), jSMxPLer, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3RtsRj6, sFMiYaMK94T, 48, 0, 65528);
                        sFMiYaMK94T = sFMiYaMK94T;
                        uthLocal6 = paymentHistoryTransactionItems.getUthLocal();
                        if (uthLocal6 != null) {
                            numUYRSwDm = uthLocal6.uYRSwDm();
                        } else {
                            numUYRSwDm = null;
                        }
                        if (numUYRSwDm != null) {
                            int iIntValue5 = numUYRSwDm.intValue();
                            uthLocal7 = paymentHistoryTransactionItems.getUthLocal();
                            if (uthLocal7 != null) {
                                numUTIfLNK2 = uthLocal7.uTIfLNK0();
                            } else {
                                numUTIfLNK2 = null;
                            }
                            sFMiYaMK94T.rJCQt16(-627092411);
                            if (numUTIfLNK2 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a11 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/txn-status-img");
                            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K5 = yse280u.N1vNRFSd.eLbhX59K(iIntValue5, sFMiYaMK94T, 0);
                            sFMiYaMK94T.rJCQt16(-627082858);
                            if (strAXYSYCVY == null) {
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_status_icon, sFMiYaMK94T, 0);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K5, strAXYSYCVY, jqavhEszJ2B0a11, null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit6 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(2035363395);
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh4;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.MkXy0K3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ArqY6z.bzHsCEa(paymentHistoryTransactionItems, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit sMxPLer(String str, String str2, androidx.compose.ui.text.ZTkvew3 zTkvew3, Integer num, androidx.compose.ui.text.ZTkvew3 zTkvew4, Integer num2, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        bsO5Vo(str, str2, zTkvew3, num, zTkvew4, num2, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit sVizei(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit sgXstV(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        f4bPf(str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit wtGiK9b(Context context, String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        net.one97.paytm.passbook.v2.util.JQAVH.eszJ2B0a(deeplink, context);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0131  */
    /* JADX WARN: Code duplicated, block: B:102:0x0138  */
    /* JADX WARN: Code duplicated, block: B:104:0x013e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0144  */
    /* JADX WARN: Code duplicated, block: B:107:0x0147  */
    /* JADX WARN: Code duplicated, block: B:109:0x014c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0152  */
    /* JADX WARN: Code duplicated, block: B:114:0x0159  */
    /* JADX WARN: Code duplicated, block: B:116:0x015d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0168  */
    /* JADX WARN: Code duplicated, block: B:121:0x016d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0180  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:135:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:138:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:143:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:152:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:159:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:162:0x0201  */
    /* JADX WARN: Code duplicated, block: B:165:0x0223  */
    /* JADX WARN: Code duplicated, block: B:168:0x023e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0243  */
    /* JADX WARN: Code duplicated, block: B:172:0x0248  */
    /* JADX WARN: Code duplicated, block: B:175:0x0250  */
    /* JADX WARN: Code duplicated, block: B:176:0x0255  */
    /* JADX WARN: Code duplicated, block: B:178:0x0259  */
    /* JADX WARN: Code duplicated, block: B:184:0x026b  */
    /* JADX WARN: Code duplicated, block: B:185:0x026e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0274  */
    /* JADX WARN: Code duplicated, block: B:190:0x027e  */
    /* JADX WARN: Code duplicated, block: B:194:0x028a  */
    /* JADX WARN: Code duplicated, block: B:197:0x0294  */
    /* JADX WARN: Code duplicated, block: B:198:0x0299  */
    /* JADX WARN: Code duplicated, block: B:201:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:203:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:204:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:210:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:212:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:215:0x02e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:219:0x0302  */
    /* JADX WARN: Code duplicated, block: B:220:0x0317 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x0319  */
    /* JADX WARN: Code duplicated, block: B:222:0x032e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0337  */
    /* JADX WARN: Code duplicated, block: B:226:0x0346  */
    /* JADX WARN: Code duplicated, block: B:229:0x037b  */
    /* JADX WARN: Code duplicated, block: B:230:0x037d  */
    /* JADX WARN: Code duplicated, block: B:233:0x0384  */
    /* JADX WARN: Code duplicated, block: B:235:0x038a  */
    /* JADX WARN: Code duplicated, block: B:238:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:240:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:243:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:246:0x040b  */
    /* JADX WARN: Code duplicated, block: B:247:0x040f  */
    /* JADX WARN: Code duplicated, block: B:250:0x0430  */
    /* JADX WARN: Code duplicated, block: B:252:0x043e  */
    /* JADX WARN: Code duplicated, block: B:255:0x0495  */
    /* JADX WARN: Code duplicated, block: B:258:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:259:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:262:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:264:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:267:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:270:0x0510  */
    /* JADX WARN: Code duplicated, block: B:273:0x0519  */
    /* JADX WARN: Code duplicated, block: B:274:0x0521  */
    /* JADX WARN: Code duplicated, block: B:277:0x0555  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:280:0x0561  */
    /* JADX WARN: Code duplicated, block: B:281:0x0565  */
    /* JADX WARN: Code duplicated, block: B:284:0x0584  */
    /* JADX WARN: Code duplicated, block: B:286:0x0592  */
    /* JADX WARN: Code duplicated, block: B:289:0x05af  */
    /* JADX WARN: Code duplicated, block: B:297:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:300:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:301:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:303:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:306:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:309:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:311:0x0609  */
    /* JADX WARN: Code duplicated, block: B:315:0x064a  */
    /* JADX WARN: Code duplicated, block: B:317:0x0650  */
    /* JADX WARN: Code duplicated, block: B:318:0x0655  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:321:0x065e  */
    /* JADX WARN: Code duplicated, block: B:322:0x0660  */
    /* JADX WARN: Code duplicated, block: B:325:0x06af  */
    /* JADX WARN: Code duplicated, block: B:327:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:328:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:332:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:337:0x0745  */
    /* JADX WARN: Code duplicated, block: B:340:0x0751  */
    /* JADX WARN: Code duplicated, block: B:341:0x0755  */
    /* JADX WARN: Code duplicated, block: B:344:0x0774  */
    /* JADX WARN: Code duplicated, block: B:346:0x0782  */
    /* JADX WARN: Code duplicated, block: B:349:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:352:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:355:0x084a  */
    /* JADX WARN: Code duplicated, block: B:359:0x0865  */
    /* JADX WARN: Code duplicated, block: B:361:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x0105  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:85:0x010e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0118  */
    /* JADX WARN: Code duplicated, block: B:91:0x011d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0121  */
    /* JADX WARN: Code duplicated, block: B:95:0x0127  */
    /* JADX WARN: Code duplicated, block: B:96:0x012a  */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v38 */
    public static final void ydGaB1bU(final PaymentHistoryTransactionItems transaction, final int i10, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, androidx.compose.ui.graphics.ANa7XE aNa7XE, final Function0 onItemClick, Function2 function2, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z16;
        int i18;
        int i19;
        boolean z17;
        int i20;
        int i21;
        boolean z18;
        int i22;
        int i23;
        boolean z19;
        int i24;
        int i25;
        boolean z20;
        int i26;
        int i27;
        androidx.compose.ui.graphics.ANa7XE aNa7XE2;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        androidx.compose.ui.graphics.ANa7XE aNa7XE3;
        Function2 function3;
        androidx.compose.ui.JQAVH jqavh2;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        float fQLLw0g;
        Mg.Jg4Z0Io9 uthLocal;
        String strIvfTYNl;
        Mg.Jg4Z0Io9 uthLocal2;
        String strRjljd6i;
        SecondPartyInfo secondPartyInfo;
        String name;
        Mg.Jg4Z0Io9 uthLocal3;
        String str;
        Mg.Jg4Z0Io9 uthLocal4;
        String strELbhX59K;
        int i35;
        final String str2;
        long jSMxPLer;
        String str3;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2;
        H2DWl h2DWlEszJ2B0a;
        androidx.compose.ui.JQAVH.MY3jR mY3jR3;
        Object obj;
        androidx.compose.ui.JQAVH jqavhQ1ORKN;
        boolean z25;
        Object objSgXstV3;
        boolean zMTWLV;
        Object objSgXstV4;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Mg.Jg4Z0Io9 uthLocal5;
        androidx.compose.ui.graphics.ANa7XE aNa7XERjljd6i;
        ?? r10;
        long jSMxPLer2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        Mg.Jg4Z0Io9 uthLocal6;
        String str4;
        Mg.Jg4Z0Io9 uthLocal7;
        androidx.compose.ui.graphics.ANa7XE aNa7XERjljd6i2;
        long jSMxPLer3;
        Unit unit;
        Mg.LNd998w lNd998wZPJpxWz;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        Object objSgXstV5;
        final Function2 function4;
        final boolean z26;
        final androidx.compose.ui.JQAVH jqavh3;
        final boolean z27;
        final boolean z28;
        final boolean z29;
        final androidx.compose.ui.graphics.ANa7XE aNa7XE4;
        final boolean z30;
        final boolean z31;
        Mg.Jg4Z0Io9 uthLocal8;
        Object objQ1ORKN;
        Unit unit2;
        Mg.Jg4Z0Io9 uthLocal9;
        Integer numOsx7Pl0E;
        String strQLLw0g;
        Mg.LNd998w lNd998wZPJpxWz2;
        String str5;
        String strDUI84;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2068700690);
        if ((i13 & 1) != 0) {
            i14 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i14 = (sFMiYaMK94T.aNB31q(transaction) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        if ((i13 & 2) == 0) {
            if ((i11 & 48) == 0) {
                i15 = 32;
                i14 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
            }
            i16 = i13 & 8;
            if (i16 != 0) {
                i14 |= 3072;
                z16 = z11;
                i17 = 4;
            } else {
                i17 = 4;
                if ((i11 & 3072) == 0) {
                    z16 = z11;
                    if (sFMiYaMK94T.rtsRj(z16)) {
                        i18 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i18 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i14 |= i18;
                } else {
                    z16 = z11;
                }
            }
            i19 = i13 & 16;
            if (i19 != 0) {
                if ((i11 & 24576) == 0) {
                    z17 = z12;
                    if (sFMiYaMK94T.rtsRj(z17)) {
                        i20 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i20 = 8192;
                    }
                    i14 |= i20;
                }
                i21 = i13 & 32;
                if (i21 != 0) {
                    i14 |= 196608;
                    z18 = z13;
                } else {
                    z18 = z13;
                    if ((i11 & 196608) == 0) {
                        if (sFMiYaMK94T.rtsRj(z18)) {
                            i22 = 131072;
                        } else {
                            i22 = 65536;
                        }
                        i14 |= i22;
                    }
                }
                i23 = i13 & 64;
                if (i23 != 0) {
                    if ((i11 & 1572864) == 0) {
                        z19 = z14;
                        if (sFMiYaMK94T.rtsRj(z19)) {
                            i24 = 1048576;
                        } else {
                            i24 = 524288;
                        }
                        i14 |= i24;
                    }
                    i25 = i13 & 128;
                    if (i25 != 0) {
                        i14 |= 12582912;
                        z20 = z15;
                    } else {
                        z20 = z15;
                        if ((i11 & 12582912) == 0) {
                            if (sFMiYaMK94T.rtsRj(z20)) {
                                i26 = 8388608;
                            } else {
                                i26 = 4194304;
                            }
                            i14 |= i26;
                        }
                    }
                    i27 = i13 & 256;
                    if (i27 != 0) {
                        i14 |= 100663296;
                        aNa7XE2 = aNa7XE;
                    } else {
                        aNa7XE2 = aNa7XE;
                        if ((i11 & 100663296) == 0) {
                            if (sFMiYaMK94T.mTWLV(aNa7XE2)) {
                                i28 = 67108864;
                            } else {
                                i28 = 33554432;
                            }
                            i14 |= i28;
                        }
                    }
                    if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        i14 |= 805306368;
                    } else if ((i11 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(onItemClick)) {
                            i29 = 536870912;
                        } else {
                            i29 = 268435456;
                        }
                        i14 |= i29;
                    }
                    i30 = 1024 & i13;
                    if (i30 != 0) {
                        i31 = i12 | 6;
                    } else if ((i12 & 6) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i32 = i17;
                        } else {
                            i32 = 2;
                        }
                        i31 = i12 | i32;
                    } else {
                        i31 = i12;
                    }
                    i33 = 2048 & i13;
                    if (i33 != 0) {
                        i31 |= 48;
                    } else if ((i12 & 48) != 0) {
                        if (!sFMiYaMK94T.mTWLV(jqavh)) {
                            i15 = 16;
                        }
                        i31 |= i15;
                    }
                    i34 = i31;
                    if ((i14 & 306783251) != 306783250 && (i34 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.qLLw0g();
                        aNa7XE4 = aNa7XE2;
                        z28 = z17;
                        z31 = z16;
                        z27 = z10;
                        jqavh3 = jqavh;
                        z26 = z20;
                        z29 = z19;
                        z30 = z18;
                        function4 = function2;
                    } else {
                        if ((i13 & 4) != 0) {
                            z21 = false;
                        } else {
                            z21 = z10;
                        }
                        if (i16 != 0) {
                            z16 = false;
                        }
                        if (i19 != 0) {
                            z22 = true;
                        } else {
                            z22 = z17;
                        }
                        if (i21 != 0) {
                            z18 = false;
                        }
                        if (i23 != 0) {
                            z23 = false;
                        } else {
                            z23 = z19;
                        }
                        if (i25 != 0) {
                            z24 = true;
                        } else {
                            z24 = z20;
                        }
                        if (i27 != 0) {
                            aNa7XE3 = null;
                        } else {
                            aNa7XE3 = aNa7XE2;
                        }
                        if (i30 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i33 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                        }
                        sFMiYaMK94T.rJCQt16(918811985);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                            sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                            objSgXstV = fjjWA4NIvfTYNl;
                        }
                        fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(918814533);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                        uthLocal = transaction.getUthLocal();
                        if (uthLocal != null) {
                            strIvfTYNl = uthLocal.ivfTYNl();
                        } else {
                            strIvfTYNl = null;
                        }
                        if (strIvfTYNl == null) {
                            strIvfTYNl = "";
                        }
                        uthLocal2 = transaction.getUthLocal();
                        if (uthLocal2 != null) {
                            strRjljd6i = uthLocal2.rjljd6i();
                        } else {
                            strRjljd6i = null;
                        }
                        if (strRjljd6i != null || strRjljd6i.length() == 0) {
                            secondPartyInfo = transaction.getSecondPartyInfo();
                            if (secondPartyInfo != null) {
                                name = secondPartyInfo.getName();
                            } else {
                                name = null;
                            }
                        } else {
                            Mg.Jg4Z0Io9 uthLocal10 = transaction.getUthLocal();
                            if (uthLocal10 != null) {
                                name = uthLocal10.rjljd6i();
                            } else {
                                name = null;
                            }
                        }
                        uthLocal3 = transaction.getUthLocal();
                        if (uthLocal3 != null || (strDUI84 = uthLocal3.dUI84()) == null) {
                            str = "";
                        } else {
                            str = strDUI84;
                        }
                        uthLocal4 = transaction.getUthLocal();
                        if (uthLocal4 != null) {
                            strELbhX59K = uthLocal4.mTWLV();
                        } else {
                            strELbhX59K = null;
                        }
                        sFMiYaMK94T.rJCQt16(918828794);
                        if (strELbhX59K == null) {
                            int i36 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                            if (name == null) {
                                str5 = "";
                            } else {
                                str5 = name;
                            }
                            Object[] objArr = {str5, str, strIvfTYNl};
                            i35 = 0;
                            strELbhX59K = yse280u.JQAVH.eLbhX59K(i36, objArr, sFMiYaMK94T, 0);
                        } else {
                            i35 = 0;
                        }
                        str2 = strELbhX59K;
                        sFMiYaMK94T.uYRSwDm();
                        yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                        sFMiYaMK94T.rJCQt16(918838296);
                        if (aNa7XE3 == null) {
                            jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                        } else {
                            jSMxPLer = aNa7XE3.sMxPLer();
                        }
                        long j10 = jSMxPLer;
                        sFMiYaMK94T.uYRSwDm();
                        if (z18 || !z23) {
                            str3 = strIvfTYNl;
                            mY3jR2 = mY3jR;
                            if (z18) {
                                h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                            } else if (z23) {
                                h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                            } else {
                                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                            }
                        } else {
                            str3 = strIvfTYNl;
                            mY3jR2 = mY3jR;
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.osx7Pl0E(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a());
                        }
                        mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        if (z22) {
                            obj = null;
                            jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                        } else {
                            obj = null;
                            jqavhQ1ORKN = mY3jR3;
                        }
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j10, null, 2, null));
                        String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(918884374);
                        if ((1879048192 & i14) == 536870912) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z25 || objSgXstV3 == mY3jR2.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ArqY6z.sVizei(onItemClick);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl, vVpVRy, null, false, strAXYSYCVY, null, (Function0) objSgXstV3, 20, null);
                        sFMiYaMK94T.rJCQt16(918886007);
                        zMTWLV = sFMiYaMK94T.mTWLV(str2);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV4 == mY3jR2.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY, false, (Function1) objSgXstV4, 1, null);
                        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                        function0EszJ2B0a = mY3jR5.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
                        function2AXYSYCVY = mY3jR5.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                        float f10 = 16;
                        androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(12));
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR4.q1ORKN(), sFMiYaMK94T, 54);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
                        function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                        function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                        uthLocal5 = transaction.getUthLocal();
                        if (uthLocal5 != null || (lNd998wZPJpxWz2 = uthLocal5.zPJpxWz()) == null) {
                            aNa7XERjljd6i = null;
                        } else {
                            aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(lNd998wZPJpxWz2.eszJ2B0a()));
                        }
                        sFMiYaMK94T.rJCQt16(-128106902);
                        if (aNa7XERjljd6i == null) {
                            r10 = 0;
                            jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                        } else {
                            r10 = 0;
                            jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), r10);
                        iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                        function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
                        function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                        if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        uthLocal6 = transaction.getUthLocal();
                        if (uthLocal6 != null || (strQLLw0g = uthLocal6.qLLw0g()) == null) {
                            str4 = null;
                        } else {
                            if (strQLLw0g.length() == 0) {
                                str4 = null;
                            } else {
                                str4 = strQLLw0g;
                            }
                        }
                        sFMiYaMK94T.rJCQt16(-1648402336);
                        if (str4 == null) {
                            unit = null;
                        } else {
                            androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                            uthLocal7 = transaction.getUthLocal();
                            if (uthLocal7 != null || (lNd998wZPJpxWz = uthLocal7.zPJpxWz()) == null) {
                                aNa7XERjljd6i2 = null;
                            } else {
                                aNa7XERjljd6i2 = androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(lNd998wZPJpxWz.aXYSYCVY()));
                            }
                            sFMiYaMK94T.rJCQt16(-1648397195);
                            if (aNa7XERjljd6i2 == null) {
                                jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                            } else {
                                jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                            }
                            long j11 = jSMxPLer3;
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY, sFMiYaMK94T, 48, 0, 65528);
                            unit = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-1648403550);
                        if (unit == null) {
                            uthLocal8 = transaction.getUthLocal();
                            if (uthLocal8 != null) {
                                objQ1ORKN = uthLocal8.q1ORKN();
                            } else {
                                objQ1ORKN = null;
                            }
                            sFMiYaMK94T.rJCQt16(-1648384473);
                            if (objQ1ORKN == null) {
                                unit2 = null;
                            } else {
                                com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                                unit2 = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            sFMiYaMK94T.rJCQt16(-1648385309);
                            if (unit2 == null) {
                                uthLocal9 = transaction.getUthLocal();
                                if (uthLocal9 != null) {
                                    numOsx7Pl0E = uthLocal9.osx7Pl0E();
                                } else {
                                    numOsx7Pl0E = null;
                                }
                                sFMiYaMK94T.rJCQt16(151179631);
                                if (numOsx7Pl0E != null) {
                                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                sFMiYaMK94T.uYRSwDm();
                                Unit unit4 = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            Unit unit5 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                        function0EszJ2B0a4 = mY3jR5.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                        function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                        boolean zAreEqual = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                        sFMiYaMK94T.rJCQt16(-1648332739);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                            objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ArqY6z.aNB31q(fjjWA4N);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Function2 function5 = function3;
                        nyeBEo(transaction, i10, str3, z16, zAreEqual, vVpVRy, function5, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.rJCQt16(-211294754);
                        if (z24) {
                            androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function4 = function5;
                        z26 = z24;
                        jqavh3 = jqavh4;
                        z27 = z21;
                        z28 = z22;
                        z29 = z23;
                        aNa7XE4 = aNa7XE3;
                        z30 = z18;
                        z31 = z16;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.UhFXwfhx
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return ArqY6z.fIz14cTt(transaction, i10, z27, z31, z28, z30, z29, z26, aNa7XE4, onItemClick, function4, jqavh3, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i14 |= 1572864;
                z19 = z14;
                i25 = i13 & 128;
                if (i25 != 0) {
                    i14 |= 12582912;
                    z20 = z15;
                } else {
                    z20 = z15;
                    if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.rtsRj(z20)) {
                            i26 = 8388608;
                        } else {
                            i26 = 4194304;
                        }
                        i14 |= i26;
                    }
                }
                i27 = i13 & 256;
                if (i27 != 0) {
                    i14 |= 100663296;
                    aNa7XE2 = aNa7XE;
                } else {
                    aNa7XE2 = aNa7XE;
                    if ((i11 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(aNa7XE2)) {
                            i28 = 67108864;
                        } else {
                            i28 = 33554432;
                        }
                        i14 |= i28;
                    }
                }
                if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i14 |= 805306368;
                } else if ((i11 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onItemClick)) {
                        i29 = 536870912;
                    } else {
                        i29 = 268435456;
                    }
                    i14 |= i29;
                }
                i30 = 1024 & i13;
                if (i30 != 0) {
                    i31 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i32 = i17;
                    } else {
                        i32 = 2;
                    }
                    i31 = i12 | i32;
                } else {
                    i31 = i12;
                }
                i33 = 2048 & i13;
                if (i33 != 0) {
                    i31 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (!sFMiYaMK94T.mTWLV(jqavh)) {
                        i15 = 16;
                    }
                    i31 |= i15;
                }
                i34 = i31;
                if ((i14 & 306783251) != 306783250) {
                    if ((i13 & 4) != 0) {
                        z21 = false;
                    } else {
                        z21 = z10;
                    }
                    if (i16 != 0) {
                        z16 = false;
                    }
                    if (i19 != 0) {
                        z22 = true;
                    } else {
                        z22 = z17;
                    }
                    if (i21 != 0) {
                        z18 = false;
                    }
                    if (i23 != 0) {
                        z23 = false;
                    } else {
                        z23 = z19;
                    }
                    if (i25 != 0) {
                        z24 = true;
                    } else {
                        z24 = z20;
                    }
                    if (i27 != 0) {
                        aNa7XE3 = null;
                    } else {
                        aNa7XE3 = aNa7XE2;
                    }
                    if (i30 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i33 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                    }
                    sFMiYaMK94T.rJCQt16(918811985);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl2 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl2);
                        objSgXstV = fjjWA4NIvfTYNl2;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(918814533);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                    uthLocal = transaction.getUthLocal();
                    if (uthLocal != null) {
                        strIvfTYNl = uthLocal.ivfTYNl();
                    } else {
                        strIvfTYNl = null;
                    }
                    if (strIvfTYNl == null) {
                        strIvfTYNl = "";
                    }
                    uthLocal2 = transaction.getUthLocal();
                    if (uthLocal2 != null) {
                        strRjljd6i = uthLocal2.rjljd6i();
                    } else {
                        strRjljd6i = null;
                    }
                    if (strRjljd6i != null) {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    } else {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    }
                    uthLocal3 = transaction.getUthLocal();
                    if (uthLocal3 != null) {
                        str = "";
                    } else {
                        str = "";
                    }
                    uthLocal4 = transaction.getUthLocal();
                    if (uthLocal4 != null) {
                        strELbhX59K = uthLocal4.mTWLV();
                    } else {
                        strELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(918828794);
                    if (strELbhX59K == null) {
                        int i37 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                        if (name == null) {
                            str5 = "";
                        } else {
                            str5 = name;
                        }
                        Object[] objArr2 = {str5, str, strIvfTYNl};
                        i35 = 0;
                        strELbhX59K = yse280u.JQAVH.eLbhX59K(i37, objArr2, sFMiYaMK94T, 0);
                    } else {
                        i35 = 0;
                    }
                    str2 = strELbhX59K;
                    sFMiYaMK94T.uYRSwDm();
                    yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                    sFMiYaMK94T.rJCQt16(918838296);
                    if (aNa7XE3 == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                    } else {
                        jSMxPLer = aNa7XE3.sMxPLer();
                    }
                    long j12 = jSMxPLer;
                    sFMiYaMK94T.uYRSwDm();
                    if (z18) {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    } else {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    }
                    mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z22) {
                        obj = null;
                        jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    } else {
                        obj = null;
                        jqavhQ1ORKN = mY3jR3;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j12, null, 2, null));
                    String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(918884374);
                    if ((1879048192 & i14) == 536870912) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z25) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl2, vVpVRy2, null, false, strAXYSYCVY2, null, (Function0) objSgXstV3, 20, null);
                    sFMiYaMK94T.rJCQt16(918886007);
                    zMTWLV = sFMiYaMK94T.mTWLV(str2);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY2, false, (Function1) objSgXstV4, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                    function0EszJ2B0a = mY3jR7.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR7.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
                    function2AXYSYCVY = mY3jR7.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    float f11 = 16;
                    androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(12));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.ivfTYNl(), mY3jR6.q1ORKN(), sFMiYaMK94T, 54);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g2);
                    function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR7.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR7.dUI84());
                    function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR7.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                    uthLocal5 = transaction.getUthLocal();
                    if (uthLocal5 != null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = null;
                    }
                    sFMiYaMK94T.rJCQt16(-128106902);
                    if (aNa7XERjljd6i == null) {
                        r10 = 0;
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                    } else {
                        r10 = 0;
                        jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a3, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR6.ivfTYNl(), r10);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
                    function0EszJ2B0a3 = mY3jR7.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR7.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp7, mY3jR7.dUI84());
                    function2AXYSYCVY3 = mY3jR7.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E7, mY3jR7.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    uthLocal6 = transaction.getUthLocal();
                    if (uthLocal6 != null) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648402336);
                    if (str4 == null) {
                        unit = null;
                    } else {
                        androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                        uthLocal7 = transaction.getUthLocal();
                        if (uthLocal7 != null) {
                            aNa7XERjljd6i2 = null;
                        } else {
                            aNa7XERjljd6i2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648397195);
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                        }
                        long j13 = jSMxPLer3;
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j13, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY2, sFMiYaMK94T, 48, 0, 65528);
                        unit = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648403550);
                    if (unit == null) {
                        uthLocal8 = transaction.getUthLocal();
                        if (uthLocal8 != null) {
                            objQ1ORKN = uthLocal8.q1ORKN();
                        } else {
                            objQ1ORKN = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648384473);
                        if (objQ1ORKN == null) {
                            unit2 = null;
                        } else {
                            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                            unit2 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-1648385309);
                        if (unit2 == null) {
                            uthLocal9 = transaction.getUthLocal();
                            if (uthLocal9 != null) {
                                numOsx7Pl0E = uthLocal9.osx7Pl0E();
                            } else {
                                numOsx7Pl0E = null;
                            }
                            sFMiYaMK94T.rJCQt16(151179631);
                            if (numOsx7Pl0E != null) {
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                                Unit unit6 = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            Unit unit7 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit8 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
                    function0EszJ2B0a4 = mY3jR7.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a4, mY3jR7.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp8, mY3jR7.dUI84());
                    function2AXYSYCVY4 = mY3jR7.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E8, mY3jR7.osx7Pl0E());
                    boolean zAreEqual2 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                    sFMiYaMK94T.rJCQt16(-1648332739);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.aNB31q(fjjWA4N);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Function2 function6 = function3;
                    nyeBEo(transaction, i10, str3, z16, zAreEqual2, vVpVRy2, function6, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-211294754);
                    if (z24) {
                        androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function6;
                    z26 = z24;
                    jqavh3 = jqavh5;
                    z27 = z21;
                    z28 = z22;
                    z29 = z23;
                    aNa7XE4 = aNa7XE3;
                    z30 = z18;
                    z31 = z16;
                } else {
                    if ((i13 & 4) != 0) {
                        z21 = false;
                    } else {
                        z21 = z10;
                    }
                    if (i16 != 0) {
                        z16 = false;
                    }
                    if (i19 != 0) {
                        z22 = true;
                    } else {
                        z22 = z17;
                    }
                    if (i21 != 0) {
                        z18 = false;
                    }
                    if (i23 != 0) {
                        z23 = false;
                    } else {
                        z23 = z19;
                    }
                    if (i25 != 0) {
                        z24 = true;
                    } else {
                        z24 = z20;
                    }
                    if (i27 != 0) {
                        aNa7XE3 = null;
                    } else {
                        aNa7XE3 = aNa7XE2;
                    }
                    if (i30 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i33 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                    }
                    sFMiYaMK94T.rJCQt16(918811985);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl3 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl3);
                        objSgXstV = fjjWA4NIvfTYNl3;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(918814533);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                    uthLocal = transaction.getUthLocal();
                    if (uthLocal != null) {
                        strIvfTYNl = uthLocal.ivfTYNl();
                    } else {
                        strIvfTYNl = null;
                    }
                    if (strIvfTYNl == null) {
                        strIvfTYNl = "";
                    }
                    uthLocal2 = transaction.getUthLocal();
                    if (uthLocal2 != null) {
                        strRjljd6i = uthLocal2.rjljd6i();
                    } else {
                        strRjljd6i = null;
                    }
                    if (strRjljd6i != null) {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    } else {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    }
                    uthLocal3 = transaction.getUthLocal();
                    if (uthLocal3 != null) {
                        str = "";
                    } else {
                        str = "";
                    }
                    uthLocal4 = transaction.getUthLocal();
                    if (uthLocal4 != null) {
                        strELbhX59K = uthLocal4.mTWLV();
                    } else {
                        strELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(918828794);
                    if (strELbhX59K == null) {
                        int i38 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                        if (name == null) {
                            str5 = "";
                        } else {
                            str5 = name;
                        }
                        Object[] objArr3 = {str5, str, strIvfTYNl};
                        i35 = 0;
                        strELbhX59K = yse280u.JQAVH.eLbhX59K(i38, objArr3, sFMiYaMK94T, 0);
                    } else {
                        i35 = 0;
                    }
                    str2 = strELbhX59K;
                    sFMiYaMK94T.uYRSwDm();
                    yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                    sFMiYaMK94T.rJCQt16(918838296);
                    if (aNa7XE3 == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                    } else {
                        jSMxPLer = aNa7XE3.sMxPLer();
                    }
                    long j14 = jSMxPLer;
                    sFMiYaMK94T.uYRSwDm();
                    if (z18) {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    } else {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    }
                    mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z22) {
                        obj = null;
                        jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    } else {
                        obj = null;
                        jqavhQ1ORKN = mY3jR3;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j14, null, 2, null));
                    String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(918884374);
                    if ((1879048192 & i14) == 536870912) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z25) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY3 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl3, vVpVRy3, null, false, strAXYSYCVY3, null, (Function0) objSgXstV3, 20, null);
                    sFMiYaMK94T.rJCQt16(918886007);
                    zMTWLV = sFMiYaMK94T.mTWLV(str2);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY3, false, (Function1) objSgXstV4, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR8.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                    function0EszJ2B0a = mY3jR9.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR9.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR9.dUI84());
                    function2AXYSYCVY = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR9.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    float f12 = 16;
                    androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(12));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.ivfTYNl(), mY3jR8.q1ORKN(), sFMiYaMK94T, 54);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
                    function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR9.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR9.dUI84());
                    function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR9.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                    uthLocal5 = transaction.getUthLocal();
                    if (uthLocal5 != null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = null;
                    }
                    sFMiYaMK94T.rJCQt16(-128106902);
                    if (aNa7XERjljd6i == null) {
                        r10 = 0;
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                    } else {
                        r10 = 0;
                        jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a5, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR8.ivfTYNl(), r10);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
                    function0EszJ2B0a3 = mY3jR9.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn3, mY3jR9.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11, mY3jR9.dUI84());
                    function2AXYSYCVY3 = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11, mY3jR9.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    uthLocal6 = transaction.getUthLocal();
                    if (uthLocal6 != null) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648402336);
                    if (str4 == null) {
                        unit = null;
                    } else {
                        androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                        uthLocal7 = transaction.getUthLocal();
                        if (uthLocal7 != null) {
                            aNa7XERjljd6i2 = null;
                        } else {
                            aNa7XERjljd6i2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648397195);
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                        }
                        long j15 = jSMxPLer3;
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j15, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY3, sFMiYaMK94T, 48, 0, 65528);
                        unit = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648403550);
                    if (unit == null) {
                        uthLocal8 = transaction.getUthLocal();
                        if (uthLocal8 != null) {
                            objQ1ORKN = uthLocal8.q1ORKN();
                        } else {
                            objQ1ORKN = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648384473);
                        if (objQ1ORKN == null) {
                            unit2 = null;
                        } else {
                            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                            unit2 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-1648385309);
                        if (unit2 == null) {
                            uthLocal9 = transaction.getUthLocal();
                            if (uthLocal9 != null) {
                                numOsx7Pl0E = uthLocal9.osx7Pl0E();
                            } else {
                                numOsx7Pl0E = null;
                            }
                            sFMiYaMK94T.rJCQt16(151179631);
                            if (numOsx7Pl0E != null) {
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                                Unit unit9 = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            Unit unit10 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit11 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR8.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
                    function0EszJ2B0a4 = mY3jR9.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a6, mY3jR9.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp12, mY3jR9.dUI84());
                    function2AXYSYCVY4 = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E12, mY3jR9.osx7Pl0E());
                    boolean zAreEqual3 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                    sFMiYaMK94T.rJCQt16(-1648332739);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.aNB31q(fjjWA4N);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Function2 function7 = function3;
                    nyeBEo(transaction, i10, str3, z16, zAreEqual3, vVpVRy3, function7, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-211294754);
                    if (z24) {
                        androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function7;
                    z26 = z24;
                    jqavh3 = jqavh6;
                    z27 = z21;
                    z28 = z22;
                    z29 = z23;
                    aNa7XE4 = aNa7XE3;
                    z30 = z18;
                    z31 = z16;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.UhFXwfhx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ArqY6z.fIz14cTt(transaction, i10, z27, z31, z28, z30, z29, z26, aNa7XE4, onItemClick, function4, jqavh3, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i14 |= 24576;
            z17 = z12;
            i21 = i13 & 32;
            if (i21 != 0) {
                i14 |= 196608;
                z18 = z13;
            } else {
                z18 = z13;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.rtsRj(z18)) {
                        i22 = 131072;
                    } else {
                        i22 = 65536;
                    }
                    i14 |= i22;
                }
            }
            i23 = i13 & 64;
            if (i23 != 0) {
                if ((i11 & 1572864) == 0) {
                    z19 = z14;
                    if (sFMiYaMK94T.rtsRj(z19)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i14 |= i24;
                }
                i25 = i13 & 128;
                if (i25 != 0) {
                    i14 |= 12582912;
                    z20 = z15;
                } else {
                    z20 = z15;
                    if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.rtsRj(z20)) {
                            i26 = 8388608;
                        } else {
                            i26 = 4194304;
                        }
                        i14 |= i26;
                    }
                }
                i27 = i13 & 256;
                if (i27 != 0) {
                    i14 |= 100663296;
                    aNa7XE2 = aNa7XE;
                } else {
                    aNa7XE2 = aNa7XE;
                    if ((i11 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(aNa7XE2)) {
                            i28 = 67108864;
                        } else {
                            i28 = 33554432;
                        }
                        i14 |= i28;
                    }
                }
                if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i14 |= 805306368;
                } else if ((i11 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onItemClick)) {
                        i29 = 536870912;
                    } else {
                        i29 = 268435456;
                    }
                    i14 |= i29;
                }
                i30 = 1024 & i13;
                if (i30 != 0) {
                    i31 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i32 = i17;
                    } else {
                        i32 = 2;
                    }
                    i31 = i12 | i32;
                } else {
                    i31 = i12;
                }
                i33 = 2048 & i13;
                if (i33 != 0) {
                    i31 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (!sFMiYaMK94T.mTWLV(jqavh)) {
                        i15 = 16;
                    }
                    i31 |= i15;
                }
                i34 = i31;
                if ((i14 & 306783251) != 306783250) {
                    if ((i13 & 4) != 0) {
                        z21 = false;
                    } else {
                        z21 = z10;
                    }
                    if (i16 != 0) {
                        z16 = false;
                    }
                    if (i19 != 0) {
                        z22 = true;
                    } else {
                        z22 = z17;
                    }
                    if (i21 != 0) {
                        z18 = false;
                    }
                    if (i23 != 0) {
                        z23 = false;
                    } else {
                        z23 = z19;
                    }
                    if (i25 != 0) {
                        z24 = true;
                    } else {
                        z24 = z20;
                    }
                    if (i27 != 0) {
                        aNa7XE3 = null;
                    } else {
                        aNa7XE3 = aNa7XE2;
                    }
                    if (i30 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i33 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                    }
                    sFMiYaMK94T.rJCQt16(918811985);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl4 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl4);
                        objSgXstV = fjjWA4NIvfTYNl4;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(918814533);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy4 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                    uthLocal = transaction.getUthLocal();
                    if (uthLocal != null) {
                        strIvfTYNl = uthLocal.ivfTYNl();
                    } else {
                        strIvfTYNl = null;
                    }
                    if (strIvfTYNl == null) {
                        strIvfTYNl = "";
                    }
                    uthLocal2 = transaction.getUthLocal();
                    if (uthLocal2 != null) {
                        strRjljd6i = uthLocal2.rjljd6i();
                    } else {
                        strRjljd6i = null;
                    }
                    if (strRjljd6i != null) {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    } else {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    }
                    uthLocal3 = transaction.getUthLocal();
                    if (uthLocal3 != null) {
                        str = "";
                    } else {
                        str = "";
                    }
                    uthLocal4 = transaction.getUthLocal();
                    if (uthLocal4 != null) {
                        strELbhX59K = uthLocal4.mTWLV();
                    } else {
                        strELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(918828794);
                    if (strELbhX59K == null) {
                        int i39 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                        if (name == null) {
                            str5 = "";
                        } else {
                            str5 = name;
                        }
                        Object[] objArr4 = {str5, str, strIvfTYNl};
                        i35 = 0;
                        strELbhX59K = yse280u.JQAVH.eLbhX59K(i39, objArr4, sFMiYaMK94T, 0);
                    } else {
                        i35 = 0;
                    }
                    str2 = strELbhX59K;
                    sFMiYaMK94T.uYRSwDm();
                    yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                    sFMiYaMK94T.rJCQt16(918838296);
                    if (aNa7XE3 == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                    } else {
                        jSMxPLer = aNa7XE3.sMxPLer();
                    }
                    long j16 = jSMxPLer;
                    sFMiYaMK94T.uYRSwDm();
                    if (z18) {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    } else {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    }
                    mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z22) {
                        obj = null;
                        jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    } else {
                        obj = null;
                        jqavhQ1ORKN = mY3jR3;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl4 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j16, null, 2, null));
                    String strAXYSYCVY4 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(918884374);
                    if ((1879048192 & i14) == 536870912) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z25) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY4 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl4, vVpVRy4, null, false, strAXYSYCVY4, null, (Function0) objSgXstV3, 20, null);
                    sFMiYaMK94T.rJCQt16(918886007);
                    zMTWLV = sFMiYaMK94T.mTWLV(str2);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY4, false, (Function1) objSgXstV4, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn4 = n1vNRFSd4.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR10 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn4, mY3jR10.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                    function0EszJ2B0a = mY3jR11.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR11.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR11.dUI84());
                    function2AXYSYCVY = mY3jR11.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR11.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    float f13 = 16;
                    androidx.compose.ui.JQAVH jqavhQLLw0g4 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(12));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd4.ivfTYNl(), mY3jR10.q1ORKN(), sFMiYaMK94T, 54);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g4);
                    function0EszJ2B0a2 = mY3jR11.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY4, mY3jR11.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR11.dUI84());
                    function2AXYSYCVY2 = mY3jR11.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR11.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU4 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                    uthLocal5 = transaction.getUthLocal();
                    if (uthLocal5 != null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = null;
                    }
                    sFMiYaMK94T.rJCQt16(-128106902);
                    if (aNa7XERjljd6i == null) {
                        r10 = 0;
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                    } else {
                        r10 = 0;
                        jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a7, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR10.ivfTYNl(), r10);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a8);
                    function0EszJ2B0a3 = mY3jR11.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn4, mY3jR11.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp15, mY3jR11.dUI84());
                    function2AXYSYCVY3 = mY3jR11.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E15, mY3jR11.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    uthLocal6 = transaction.getUthLocal();
                    if (uthLocal6 != null) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648402336);
                    if (str4 == null) {
                        unit = null;
                    } else {
                        androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY4 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                        uthLocal7 = transaction.getUthLocal();
                        if (uthLocal7 != null) {
                            aNa7XERjljd6i2 = null;
                        } else {
                            aNa7XERjljd6i2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648397195);
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                        }
                        long j17 = jSMxPLer3;
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j17, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY4, sFMiYaMK94T, 48, 0, 65528);
                        unit = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648403550);
                    if (unit == null) {
                        uthLocal8 = transaction.getUthLocal();
                        if (uthLocal8 != null) {
                            objQ1ORKN = uthLocal8.q1ORKN();
                        } else {
                            objQ1ORKN = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648384473);
                        if (objQ1ORKN == null) {
                            unit2 = null;
                        } else {
                            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                            unit2 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-1648385309);
                        if (unit2 == null) {
                            uthLocal9 = transaction.getUthLocal();
                            if (uthLocal9 != null) {
                                numOsx7Pl0E = uthLocal9.osx7Pl0E();
                            } else {
                                numOsx7Pl0E = null;
                            }
                            sFMiYaMK94T.rJCQt16(151179631);
                            if (numOsx7Pl0E != null) {
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                                Unit unit12 = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            Unit unit13 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit14 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhOZ7qYn4 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a8 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd4.oZ7qYn(), mY3jR10.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn4);
                    function0EszJ2B0a4 = mY3jR11.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a8, mY3jR11.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp16, mY3jR11.dUI84());
                    function2AXYSYCVY4 = mY3jR11.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E16, mY3jR11.osx7Pl0E());
                    boolean zAreEqual4 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                    sFMiYaMK94T.rJCQt16(-1648332739);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.aNB31q(fjjWA4N);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Function2 function8 = function3;
                    nyeBEo(transaction, i10, str3, z16, zAreEqual4, vVpVRy4, function8, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-211294754);
                    if (z24) {
                        androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function8;
                    z26 = z24;
                    jqavh3 = jqavh7;
                    z27 = z21;
                    z28 = z22;
                    z29 = z23;
                    aNa7XE4 = aNa7XE3;
                    z30 = z18;
                    z31 = z16;
                } else {
                    if ((i13 & 4) != 0) {
                        z21 = false;
                    } else {
                        z21 = z10;
                    }
                    if (i16 != 0) {
                        z16 = false;
                    }
                    if (i19 != 0) {
                        z22 = true;
                    } else {
                        z22 = z17;
                    }
                    if (i21 != 0) {
                        z18 = false;
                    }
                    if (i23 != 0) {
                        z23 = false;
                    } else {
                        z23 = z19;
                    }
                    if (i25 != 0) {
                        z24 = true;
                    } else {
                        z24 = z20;
                    }
                    if (i27 != 0) {
                        aNa7XE3 = null;
                    } else {
                        aNa7XE3 = aNa7XE2;
                    }
                    if (i30 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i33 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                    }
                    sFMiYaMK94T.rJCQt16(918811985);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl5 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl5);
                        objSgXstV = fjjWA4NIvfTYNl5;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(918814533);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy5 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                    uthLocal = transaction.getUthLocal();
                    if (uthLocal != null) {
                        strIvfTYNl = uthLocal.ivfTYNl();
                    } else {
                        strIvfTYNl = null;
                    }
                    if (strIvfTYNl == null) {
                        strIvfTYNl = "";
                    }
                    uthLocal2 = transaction.getUthLocal();
                    if (uthLocal2 != null) {
                        strRjljd6i = uthLocal2.rjljd6i();
                    } else {
                        strRjljd6i = null;
                    }
                    if (strRjljd6i != null) {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    } else {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    }
                    uthLocal3 = transaction.getUthLocal();
                    if (uthLocal3 != null) {
                        str = "";
                    } else {
                        str = "";
                    }
                    uthLocal4 = transaction.getUthLocal();
                    if (uthLocal4 != null) {
                        strELbhX59K = uthLocal4.mTWLV();
                    } else {
                        strELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(918828794);
                    if (strELbhX59K == null) {
                        int i310 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                        if (name == null) {
                            str5 = "";
                        } else {
                            str5 = name;
                        }
                        Object[] objArr5 = {str5, str, strIvfTYNl};
                        i35 = 0;
                        strELbhX59K = yse280u.JQAVH.eLbhX59K(i310, objArr5, sFMiYaMK94T, 0);
                    } else {
                        i35 = 0;
                    }
                    str2 = strELbhX59K;
                    sFMiYaMK94T.uYRSwDm();
                    yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                    sFMiYaMK94T.rJCQt16(918838296);
                    if (aNa7XE3 == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                    } else {
                        jSMxPLer = aNa7XE3.sMxPLer();
                    }
                    long j18 = jSMxPLer;
                    sFMiYaMK94T.uYRSwDm();
                    if (z18) {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    } else {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    }
                    mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z22) {
                        obj = null;
                        jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    } else {
                        obj = null;
                        jqavhQ1ORKN = mY3jR3;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl5 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j18, null, 2, null));
                    String strAXYSYCVY5 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(918884374);
                    if ((1879048192 & i14) == 536870912) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z25) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY5 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl5, vVpVRy5, null, false, strAXYSYCVY5, null, (Function0) objSgXstV3, 20, null);
                    sFMiYaMK94T.rJCQt16(918886007);
                    zMTWLV = sFMiYaMK94T.mTWLV(str2);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY5, false, (Function1) objSgXstV4, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn5 = n1vNRFSd5.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR12 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a9 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn5, mY3jR12.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                    function0EszJ2B0a = mY3jR13.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a9, mY3jR13.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR13.dUI84());
                    function2AXYSYCVY = mY3jR13.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E17, mY3jR13.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    float f14 = 16;
                    androidx.compose.ui.JQAVH jqavhQLLw0g5 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(12));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd5.ivfTYNl(), mY3jR12.q1ORKN(), sFMiYaMK94T, 54);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g5);
                    function0EszJ2B0a2 = mY3jR13.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY5, mY3jR13.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp18, mY3jR13.dUI84());
                    function2AXYSYCVY2 = mY3jR13.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E18, mY3jR13.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU5 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a9 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                    uthLocal5 = transaction.getUthLocal();
                    if (uthLocal5 != null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = null;
                    }
                    sFMiYaMK94T.rJCQt16(-128106902);
                    if (aNa7XERjljd6i == null) {
                        r10 = 0;
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                    } else {
                        r10 = 0;
                        jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a10 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a9, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR12.ivfTYNl(), r10);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a10);
                    function0EszJ2B0a3 = mY3jR13.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn5, mY3jR13.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp19, mY3jR13.dUI84());
                    function2AXYSYCVY3 = mY3jR13.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E19, mY3jR13.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    uthLocal6 = transaction.getUthLocal();
                    if (uthLocal6 != null) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648402336);
                    if (str4 == null) {
                        unit = null;
                    } else {
                        androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY5 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                        uthLocal7 = transaction.getUthLocal();
                        if (uthLocal7 != null) {
                            aNa7XERjljd6i2 = null;
                        } else {
                            aNa7XERjljd6i2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648397195);
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                        }
                        long j19 = jSMxPLer3;
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j19, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY5, sFMiYaMK94T, 48, 0, 65528);
                        unit = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648403550);
                    if (unit == null) {
                        uthLocal8 = transaction.getUthLocal();
                        if (uthLocal8 != null) {
                            objQ1ORKN = uthLocal8.q1ORKN();
                        } else {
                            objQ1ORKN = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648384473);
                        if (objQ1ORKN == null) {
                            unit2 = null;
                        } else {
                            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                            unit2 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-1648385309);
                        if (unit2 == null) {
                            uthLocal9 = transaction.getUthLocal();
                            if (uthLocal9 != null) {
                                numOsx7Pl0E = uthLocal9.osx7Pl0E();
                            } else {
                                numOsx7Pl0E = null;
                            }
                            sFMiYaMK94T.rJCQt16(151179631);
                            if (numOsx7Pl0E != null) {
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                                Unit unit15 = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            Unit unit16 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit17 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhOZ7qYn5 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a10 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd5.oZ7qYn(), mY3jR12.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn5);
                    function0EszJ2B0a4 = mY3jR13.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a10, mY3jR13.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp110, mY3jR13.dUI84());
                    function2AXYSYCVY4 = mY3jR13.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E110, mY3jR13.osx7Pl0E());
                    boolean zAreEqual5 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                    sFMiYaMK94T.rJCQt16(-1648332739);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.aNB31q(fjjWA4N);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Function2 function9 = function3;
                    nyeBEo(transaction, i10, str3, z16, zAreEqual5, vVpVRy5, function9, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-211294754);
                    if (z24) {
                        androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function9;
                    z26 = z24;
                    jqavh3 = jqavh8;
                    z27 = z21;
                    z28 = z22;
                    z29 = z23;
                    aNa7XE4 = aNa7XE3;
                    z30 = z18;
                    z31 = z16;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.UhFXwfhx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ArqY6z.fIz14cTt(transaction, i10, z27, z31, z28, z30, z29, z26, aNa7XE4, onItemClick, function4, jqavh3, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i14 |= 1572864;
            z19 = z14;
            i25 = i13 & 128;
            if (i25 != 0) {
                i14 |= 12582912;
                z20 = z15;
            } else {
                z20 = z15;
                if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z20)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i14 |= i26;
                }
            }
            i27 = i13 & 256;
            if (i27 != 0) {
                i14 |= 100663296;
                aNa7XE2 = aNa7XE;
            } else {
                aNa7XE2 = aNa7XE;
                if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(aNa7XE2)) {
                        i28 = 67108864;
                    } else {
                        i28 = 33554432;
                    }
                    i14 |= i28;
                }
            }
            if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i14 |= 805306368;
            } else if ((i11 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onItemClick)) {
                    i29 = 536870912;
                } else {
                    i29 = 268435456;
                }
                i14 |= i29;
            }
            i30 = 1024 & i13;
            if (i30 != 0) {
                i31 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i32 = i17;
                } else {
                    i32 = 2;
                }
                i31 = i12 | i32;
            } else {
                i31 = i12;
            }
            i33 = 2048 & i13;
            if (i33 != 0) {
                i31 |= 48;
            } else if ((i12 & 48) != 0) {
                if (!sFMiYaMK94T.mTWLV(jqavh)) {
                    i15 = 16;
                }
                i31 |= i15;
            }
            i34 = i31;
            if ((i14 & 306783251) != 306783250) {
                if ((i13 & 4) != 0) {
                    z21 = false;
                } else {
                    z21 = z10;
                }
                if (i16 != 0) {
                    z16 = false;
                }
                if (i19 != 0) {
                    z22 = true;
                } else {
                    z22 = z17;
                }
                if (i21 != 0) {
                    z18 = false;
                }
                if (i23 != 0) {
                    z23 = false;
                } else {
                    z23 = z19;
                }
                if (i25 != 0) {
                    z24 = true;
                } else {
                    z24 = z20;
                }
                if (i27 != 0) {
                    aNa7XE3 = null;
                } else {
                    aNa7XE3 = aNa7XE2;
                }
                if (i30 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i33 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                }
                sFMiYaMK94T.rJCQt16(918811985);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl6 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl6);
                    objSgXstV = fjjWA4NIvfTYNl6;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(918814533);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy6 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                uthLocal = transaction.getUthLocal();
                if (uthLocal != null) {
                    strIvfTYNl = uthLocal.ivfTYNl();
                } else {
                    strIvfTYNl = null;
                }
                if (strIvfTYNl == null) {
                    strIvfTYNl = "";
                }
                uthLocal2 = transaction.getUthLocal();
                if (uthLocal2 != null) {
                    strRjljd6i = uthLocal2.rjljd6i();
                } else {
                    strRjljd6i = null;
                }
                if (strRjljd6i != null) {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                } else {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                }
                uthLocal3 = transaction.getUthLocal();
                if (uthLocal3 != null) {
                    str = "";
                } else {
                    str = "";
                }
                uthLocal4 = transaction.getUthLocal();
                if (uthLocal4 != null) {
                    strELbhX59K = uthLocal4.mTWLV();
                } else {
                    strELbhX59K = null;
                }
                sFMiYaMK94T.rJCQt16(918828794);
                if (strELbhX59K == null) {
                    int i311 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                    if (name == null) {
                        str5 = "";
                    } else {
                        str5 = name;
                    }
                    Object[] objArr6 = {str5, str, strIvfTYNl};
                    i35 = 0;
                    strELbhX59K = yse280u.JQAVH.eLbhX59K(i311, objArr6, sFMiYaMK94T, 0);
                } else {
                    i35 = 0;
                }
                str2 = strELbhX59K;
                sFMiYaMK94T.uYRSwDm();
                yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                sFMiYaMK94T.rJCQt16(918838296);
                if (aNa7XE3 == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                } else {
                    jSMxPLer = aNa7XE3.sMxPLer();
                }
                long j110 = jSMxPLer;
                sFMiYaMK94T.uYRSwDm();
                if (z18) {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                } else {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                }
                mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z22) {
                    obj = null;
                    jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                } else {
                    obj = null;
                    jqavhQ1ORKN = mY3jR3;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl6 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j110, null, 2, null));
                String strAXYSYCVY6 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(918884374);
                if ((1879048192 & i14) == 536870912) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z25) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY6 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl6, vVpVRy6, null, false, strAXYSYCVY6, null, (Function0) objSgXstV3, 20, null);
                sFMiYaMK94T.rJCQt16(918886007);
                zMTWLV = sFMiYaMK94T.mTWLV(str2);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY6, false, (Function1) objSgXstV4, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn6 = n1vNRFSd6.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR14 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a11 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn6, mY3jR14.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh9 = jqavh2;
                function0EszJ2B0a = mY3jR15.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a11, mY3jR15.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR15.dUI84());
                function2AXYSYCVY = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111, mY3jR15.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                float f15 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g6 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(12));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd6.ivfTYNl(), mY3jR14.q1ORKN(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp112 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g6);
                function0EszJ2B0a2 = mY3jR15.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY6, mY3jR15.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp112, mY3jR15.dUI84());
                function2AXYSYCVY2 = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E112, mY3jR15.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU6 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                uthLocal5 = transaction.getUthLocal();
                if (uthLocal5 != null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = null;
                }
                sFMiYaMK94T.rJCQt16(-128106902);
                if (aNa7XERjljd6i == null) {
                    r10 = 0;
                    jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                } else {
                    r10 = 0;
                    jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a12 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a11, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR14.ivfTYNl(), r10);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp113 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a12);
                function0EszJ2B0a3 = mY3jR15.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn6, mY3jR15.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp113, mY3jR15.dUI84());
                function2AXYSYCVY3 = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E113, mY3jR15.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                uthLocal6 = transaction.getUthLocal();
                if (uthLocal6 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                sFMiYaMK94T.rJCQt16(-1648402336);
                if (str4 == null) {
                    unit = null;
                } else {
                    androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY6 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    uthLocal7 = transaction.getUthLocal();
                    if (uthLocal7 != null) {
                        aNa7XERjljd6i2 = null;
                    } else {
                        aNa7XERjljd6i2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648397195);
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                    } else {
                        jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                    }
                    long j111 = jSMxPLer3;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j111, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY6, sFMiYaMK94T, 48, 0, 65528);
                    unit = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1648403550);
                if (unit == null) {
                    uthLocal8 = transaction.getUthLocal();
                    if (uthLocal8 != null) {
                        objQ1ORKN = uthLocal8.q1ORKN();
                    } else {
                        objQ1ORKN = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648384473);
                    if (objQ1ORKN == null) {
                        unit2 = null;
                    } else {
                        com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                        unit2 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648385309);
                    if (unit2 == null) {
                        uthLocal9 = transaction.getUthLocal();
                        if (uthLocal9 != null) {
                            numOsx7Pl0E = uthLocal9.osx7Pl0E();
                        } else {
                            numOsx7Pl0E = null;
                        }
                        sFMiYaMK94T.rJCQt16(151179631);
                        if (numOsx7Pl0E != null) {
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit18 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit19 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit110 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhOZ7qYn6 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a12 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd6.oZ7qYn(), mY3jR14.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp114 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn6);
                function0EszJ2B0a4 = mY3jR15.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a12, mY3jR15.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp114, mY3jR15.dUI84());
                function2AXYSYCVY4 = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E114, mY3jR15.osx7Pl0E());
                boolean zAreEqual6 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                sFMiYaMK94T.rJCQt16(-1648332739);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.aNB31q(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                Function2 function10 = function3;
                nyeBEo(transaction, i10, str3, z16, zAreEqual6, vVpVRy6, function10, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-211294754);
                if (z24) {
                    androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function10;
                z26 = z24;
                jqavh3 = jqavh9;
                z27 = z21;
                z28 = z22;
                z29 = z23;
                aNa7XE4 = aNa7XE3;
                z30 = z18;
                z31 = z16;
            } else {
                if ((i13 & 4) != 0) {
                    z21 = false;
                } else {
                    z21 = z10;
                }
                if (i16 != 0) {
                    z16 = false;
                }
                if (i19 != 0) {
                    z22 = true;
                } else {
                    z22 = z17;
                }
                if (i21 != 0) {
                    z18 = false;
                }
                if (i23 != 0) {
                    z23 = false;
                } else {
                    z23 = z19;
                }
                if (i25 != 0) {
                    z24 = true;
                } else {
                    z24 = z20;
                }
                if (i27 != 0) {
                    aNa7XE3 = null;
                } else {
                    aNa7XE3 = aNa7XE2;
                }
                if (i30 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i33 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                }
                sFMiYaMK94T.rJCQt16(918811985);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl7 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl7);
                    objSgXstV = fjjWA4NIvfTYNl7;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(918814533);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy7 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                uthLocal = transaction.getUthLocal();
                if (uthLocal != null) {
                    strIvfTYNl = uthLocal.ivfTYNl();
                } else {
                    strIvfTYNl = null;
                }
                if (strIvfTYNl == null) {
                    strIvfTYNl = "";
                }
                uthLocal2 = transaction.getUthLocal();
                if (uthLocal2 != null) {
                    strRjljd6i = uthLocal2.rjljd6i();
                } else {
                    strRjljd6i = null;
                }
                if (strRjljd6i != null) {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                } else {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                }
                uthLocal3 = transaction.getUthLocal();
                if (uthLocal3 != null) {
                    str = "";
                } else {
                    str = "";
                }
                uthLocal4 = transaction.getUthLocal();
                if (uthLocal4 != null) {
                    strELbhX59K = uthLocal4.mTWLV();
                } else {
                    strELbhX59K = null;
                }
                sFMiYaMK94T.rJCQt16(918828794);
                if (strELbhX59K == null) {
                    int i312 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                    if (name == null) {
                        str5 = "";
                    } else {
                        str5 = name;
                    }
                    Object[] objArr7 = {str5, str, strIvfTYNl};
                    i35 = 0;
                    strELbhX59K = yse280u.JQAVH.eLbhX59K(i312, objArr7, sFMiYaMK94T, 0);
                } else {
                    i35 = 0;
                }
                str2 = strELbhX59K;
                sFMiYaMK94T.uYRSwDm();
                yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                sFMiYaMK94T.rJCQt16(918838296);
                if (aNa7XE3 == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                } else {
                    jSMxPLer = aNa7XE3.sMxPLer();
                }
                long j112 = jSMxPLer;
                sFMiYaMK94T.uYRSwDm();
                if (z18) {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                } else {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                }
                mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z22) {
                    obj = null;
                    jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                } else {
                    obj = null;
                    jqavhQ1ORKN = mY3jR3;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl7 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j112, null, 2, null));
                String strAXYSYCVY7 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(918884374);
                if ((1879048192 & i14) == 536870912) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z25) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY7 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl7, vVpVRy7, null, false, strAXYSYCVY7, null, (Function0) objSgXstV3, 20, null);
                sFMiYaMK94T.rJCQt16(918886007);
                zMTWLV = sFMiYaMK94T.mTWLV(str2);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY7, false, (Function1) objSgXstV4, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn7 = n1vNRFSd7.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR16 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a13 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn7, mY3jR16.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp115 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh10 = jqavh2;
                function0EszJ2B0a = mY3jR17.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a13, mY3jR17.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR17.dUI84());
                function2AXYSYCVY = mY3jR17.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E115, mY3jR17.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                float f16 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g7 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(12));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd7.ivfTYNl(), mY3jR16.q1ORKN(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp116 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g7);
                function0EszJ2B0a2 = mY3jR17.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY7, mY3jR17.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp116, mY3jR17.dUI84());
                function2AXYSYCVY2 = mY3jR17.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E116, mY3jR17.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU7 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a13 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                uthLocal5 = transaction.getUthLocal();
                if (uthLocal5 != null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = null;
                }
                sFMiYaMK94T.rJCQt16(-128106902);
                if (aNa7XERjljd6i == null) {
                    r10 = 0;
                    jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                } else {
                    r10 = 0;
                    jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a14 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a13, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR16.ivfTYNl(), r10);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a14);
                function0EszJ2B0a3 = mY3jR17.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn7, mY3jR17.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp117, mY3jR17.dUI84());
                function2AXYSYCVY3 = mY3jR17.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E117, mY3jR17.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                uthLocal6 = transaction.getUthLocal();
                if (uthLocal6 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                sFMiYaMK94T.rJCQt16(-1648402336);
                if (str4 == null) {
                    unit = null;
                } else {
                    androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY7 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    uthLocal7 = transaction.getUthLocal();
                    if (uthLocal7 != null) {
                        aNa7XERjljd6i2 = null;
                    } else {
                        aNa7XERjljd6i2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648397195);
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                    } else {
                        jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                    }
                    long j113 = jSMxPLer3;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j113, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY7, sFMiYaMK94T, 48, 0, 65528);
                    unit = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1648403550);
                if (unit == null) {
                    uthLocal8 = transaction.getUthLocal();
                    if (uthLocal8 != null) {
                        objQ1ORKN = uthLocal8.q1ORKN();
                    } else {
                        objQ1ORKN = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648384473);
                    if (objQ1ORKN == null) {
                        unit2 = null;
                    } else {
                        com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                        unit2 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648385309);
                    if (unit2 == null) {
                        uthLocal9 = transaction.getUthLocal();
                        if (uthLocal9 != null) {
                            numOsx7Pl0E = uthLocal9.osx7Pl0E();
                        } else {
                            numOsx7Pl0E = null;
                        }
                        sFMiYaMK94T.rJCQt16(151179631);
                        if (numOsx7Pl0E != null) {
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit111 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit112 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit113 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhOZ7qYn7 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a14 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd7.oZ7qYn(), mY3jR16.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn7);
                function0EszJ2B0a4 = mY3jR17.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a14, mY3jR17.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp118, mY3jR17.dUI84());
                function2AXYSYCVY4 = mY3jR17.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E118, mY3jR17.osx7Pl0E());
                boolean zAreEqual7 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                sFMiYaMK94T.rJCQt16(-1648332739);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.aNB31q(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                Function2 function11 = function3;
                nyeBEo(transaction, i10, str3, z16, zAreEqual7, vVpVRy7, function11, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-211294754);
                if (z24) {
                    androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function11;
                z26 = z24;
                jqavh3 = jqavh10;
                z27 = z21;
                z28 = z22;
                z29 = z23;
                aNa7XE4 = aNa7XE3;
                z30 = z18;
                z31 = z16;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.UhFXwfhx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ArqY6z.fIz14cTt(transaction, i10, z27, z31, z28, z30, z29, z26, aNa7XE4, onItemClick, function4, jqavh3, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i14 |= 48;
        i15 = 32;
        i16 = i13 & 8;
        if (i16 != 0) {
            i14 |= 3072;
            z16 = z11;
            i17 = 4;
        } else {
            i17 = 4;
            if ((i11 & 3072) == 0) {
                z16 = z11;
                if (sFMiYaMK94T.rtsRj(z16)) {
                    i18 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i18 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i14 |= i18;
            } else {
                z16 = z11;
            }
        }
        i19 = i13 & 16;
        if (i19 != 0) {
            if ((i11 & 24576) == 0) {
                z17 = z12;
                if (sFMiYaMK94T.rtsRj(z17)) {
                    i20 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i20 = 8192;
                }
                i14 |= i20;
            }
            i21 = i13 & 32;
            if (i21 != 0) {
                i14 |= 196608;
                z18 = z13;
            } else {
                z18 = z13;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.rtsRj(z18)) {
                        i22 = 131072;
                    } else {
                        i22 = 65536;
                    }
                    i14 |= i22;
                }
            }
            i23 = i13 & 64;
            if (i23 != 0) {
                if ((i11 & 1572864) == 0) {
                    z19 = z14;
                    if (sFMiYaMK94T.rtsRj(z19)) {
                        i24 = 1048576;
                    } else {
                        i24 = 524288;
                    }
                    i14 |= i24;
                }
                i25 = i13 & 128;
                if (i25 != 0) {
                    i14 |= 12582912;
                    z20 = z15;
                } else {
                    z20 = z15;
                    if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.rtsRj(z20)) {
                            i26 = 8388608;
                        } else {
                            i26 = 4194304;
                        }
                        i14 |= i26;
                    }
                }
                i27 = i13 & 256;
                if (i27 != 0) {
                    i14 |= 100663296;
                    aNa7XE2 = aNa7XE;
                } else {
                    aNa7XE2 = aNa7XE;
                    if ((i11 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(aNa7XE2)) {
                            i28 = 67108864;
                        } else {
                            i28 = 33554432;
                        }
                        i14 |= i28;
                    }
                }
                if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i14 |= 805306368;
                } else if ((i11 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onItemClick)) {
                        i29 = 536870912;
                    } else {
                        i29 = 268435456;
                    }
                    i14 |= i29;
                }
                i30 = 1024 & i13;
                if (i30 != 0) {
                    i31 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i32 = i17;
                    } else {
                        i32 = 2;
                    }
                    i31 = i12 | i32;
                } else {
                    i31 = i12;
                }
                i33 = 2048 & i13;
                if (i33 != 0) {
                    i31 |= 48;
                } else if ((i12 & 48) != 0) {
                    if (!sFMiYaMK94T.mTWLV(jqavh)) {
                        i15 = 16;
                    }
                    i31 |= i15;
                }
                i34 = i31;
                if ((i14 & 306783251) != 306783250) {
                    if ((i13 & 4) != 0) {
                        z21 = false;
                    } else {
                        z21 = z10;
                    }
                    if (i16 != 0) {
                        z16 = false;
                    }
                    if (i19 != 0) {
                        z22 = true;
                    } else {
                        z22 = z17;
                    }
                    if (i21 != 0) {
                        z18 = false;
                    }
                    if (i23 != 0) {
                        z23 = false;
                    } else {
                        z23 = z19;
                    }
                    if (i25 != 0) {
                        z24 = true;
                    } else {
                        z24 = z20;
                    }
                    if (i27 != 0) {
                        aNa7XE3 = null;
                    } else {
                        aNa7XE3 = aNa7XE2;
                    }
                    if (i30 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i33 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                    }
                    sFMiYaMK94T.rJCQt16(918811985);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl8 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl8);
                        objSgXstV = fjjWA4NIvfTYNl8;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(918814533);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy8 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                    uthLocal = transaction.getUthLocal();
                    if (uthLocal != null) {
                        strIvfTYNl = uthLocal.ivfTYNl();
                    } else {
                        strIvfTYNl = null;
                    }
                    if (strIvfTYNl == null) {
                        strIvfTYNl = "";
                    }
                    uthLocal2 = transaction.getUthLocal();
                    if (uthLocal2 != null) {
                        strRjljd6i = uthLocal2.rjljd6i();
                    } else {
                        strRjljd6i = null;
                    }
                    if (strRjljd6i != null) {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    } else {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    }
                    uthLocal3 = transaction.getUthLocal();
                    if (uthLocal3 != null) {
                        str = "";
                    } else {
                        str = "";
                    }
                    uthLocal4 = transaction.getUthLocal();
                    if (uthLocal4 != null) {
                        strELbhX59K = uthLocal4.mTWLV();
                    } else {
                        strELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(918828794);
                    if (strELbhX59K == null) {
                        int i313 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                        if (name == null) {
                            str5 = "";
                        } else {
                            str5 = name;
                        }
                        Object[] objArr8 = {str5, str, strIvfTYNl};
                        i35 = 0;
                        strELbhX59K = yse280u.JQAVH.eLbhX59K(i313, objArr8, sFMiYaMK94T, 0);
                    } else {
                        i35 = 0;
                    }
                    str2 = strELbhX59K;
                    sFMiYaMK94T.uYRSwDm();
                    yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                    sFMiYaMK94T.rJCQt16(918838296);
                    if (aNa7XE3 == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                    } else {
                        jSMxPLer = aNa7XE3.sMxPLer();
                    }
                    long j114 = jSMxPLer;
                    sFMiYaMK94T.uYRSwDm();
                    if (z18) {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    } else {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    }
                    mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z22) {
                        obj = null;
                        jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    } else {
                        obj = null;
                        jqavhQ1ORKN = mY3jR3;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl8 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j114, null, 2, null));
                    String strAXYSYCVY8 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(918884374);
                    if ((1879048192 & i14) == 536870912) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z25) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY8 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl8, vVpVRy8, null, false, strAXYSYCVY8, null, (Function0) objSgXstV3, 20, null);
                    sFMiYaMK94T.rJCQt16(918886007);
                    zMTWLV = sFMiYaMK94T.mTWLV(str2);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp8 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY8, false, (Function1) objSgXstV4, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd8 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn8 = n1vNRFSd8.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR18 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a15 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn8, mY3jR18.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp119 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp8);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR19 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh11 = jqavh2;
                    function0EszJ2B0a = mY3jR19.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a15, mY3jR19.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp119, mY3jR19.dUI84());
                    function2AXYSYCVY = mY3jR19.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E119, mY3jR19.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt13 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    float f17 = 16;
                    androidx.compose.ui.JQAVH jqavhQLLw0g8 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f17), fxz8mb.GU39Hcg.qLLw0g(12));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY8 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd8.ivfTYNl(), mY3jR18.q1ORKN(), sFMiYaMK94T, 54);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g8);
                    function0EszJ2B0a2 = mY3jR19.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY8, mY3jR19.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1110, mY3jR19.dUI84());
                    function2AXYSYCVY2 = mY3jR19.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1110, mY3jR19.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU8 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a15 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                    uthLocal5 = transaction.getUthLocal();
                    if (uthLocal5 != null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = null;
                    }
                    sFMiYaMK94T.rJCQt16(-128106902);
                    if (aNa7XERjljd6i == null) {
                        r10 = 0;
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                    } else {
                        r10 = 0;
                        jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a16 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a15, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR18.ivfTYNl(), r10);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1111 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a16);
                    function0EszJ2B0a3 = mY3jR19.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn8, mY3jR19.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp1111, mY3jR19.dUI84());
                    function2AXYSYCVY3 = mY3jR19.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E1111, mY3jR19.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    uthLocal6 = transaction.getUthLocal();
                    if (uthLocal6 != null) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648402336);
                    if (str4 == null) {
                        unit = null;
                    } else {
                        androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY8 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                        uthLocal7 = transaction.getUthLocal();
                        if (uthLocal7 != null) {
                            aNa7XERjljd6i2 = null;
                        } else {
                            aNa7XERjljd6i2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648397195);
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                        }
                        long j115 = jSMxPLer3;
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j115, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY8, sFMiYaMK94T, 48, 0, 65528);
                        unit = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648403550);
                    if (unit == null) {
                        uthLocal8 = transaction.getUthLocal();
                        if (uthLocal8 != null) {
                            objQ1ORKN = uthLocal8.q1ORKN();
                        } else {
                            objQ1ORKN = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648384473);
                        if (objQ1ORKN == null) {
                            unit2 = null;
                        } else {
                            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                            unit2 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-1648385309);
                        if (unit2 == null) {
                            uthLocal9 = transaction.getUthLocal();
                            if (uthLocal9 != null) {
                                numOsx7Pl0E = uthLocal9.osx7Pl0E();
                            } else {
                                numOsx7Pl0E = null;
                            }
                            sFMiYaMK94T.rJCQt16(151179631);
                            if (numOsx7Pl0E != null) {
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                                Unit unit114 = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            Unit unit115 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit116 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhOZ7qYn8 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f17), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a16 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd8.oZ7qYn(), mY3jR18.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1112 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn8);
                    function0EszJ2B0a4 = mY3jR19.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a16, mY3jR19.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp1112, mY3jR19.dUI84());
                    function2AXYSYCVY4 = mY3jR19.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E1112, mY3jR19.osx7Pl0E());
                    boolean zAreEqual8 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                    sFMiYaMK94T.rJCQt16(-1648332739);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.aNB31q(fjjWA4N);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Function2 function12 = function3;
                    nyeBEo(transaction, i10, str3, z16, zAreEqual8, vVpVRy8, function12, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-211294754);
                    if (z24) {
                        androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function12;
                    z26 = z24;
                    jqavh3 = jqavh11;
                    z27 = z21;
                    z28 = z22;
                    z29 = z23;
                    aNa7XE4 = aNa7XE3;
                    z30 = z18;
                    z31 = z16;
                } else {
                    if ((i13 & 4) != 0) {
                        z21 = false;
                    } else {
                        z21 = z10;
                    }
                    if (i16 != 0) {
                        z16 = false;
                    }
                    if (i19 != 0) {
                        z22 = true;
                    } else {
                        z22 = z17;
                    }
                    if (i21 != 0) {
                        z18 = false;
                    }
                    if (i23 != 0) {
                        z23 = false;
                    } else {
                        z23 = z19;
                    }
                    if (i25 != 0) {
                        z24 = true;
                    } else {
                        z24 = z20;
                    }
                    if (i27 != 0) {
                        aNa7XE3 = null;
                    } else {
                        aNa7XE3 = aNa7XE2;
                    }
                    if (i30 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i33 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                    }
                    sFMiYaMK94T.rJCQt16(918811985);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl9 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl9);
                        objSgXstV = fjjWA4NIvfTYNl9;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(918814533);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy9 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                    uthLocal = transaction.getUthLocal();
                    if (uthLocal != null) {
                        strIvfTYNl = uthLocal.ivfTYNl();
                    } else {
                        strIvfTYNl = null;
                    }
                    if (strIvfTYNl == null) {
                        strIvfTYNl = "";
                    }
                    uthLocal2 = transaction.getUthLocal();
                    if (uthLocal2 != null) {
                        strRjljd6i = uthLocal2.rjljd6i();
                    } else {
                        strRjljd6i = null;
                    }
                    if (strRjljd6i != null) {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    } else {
                        secondPartyInfo = transaction.getSecondPartyInfo();
                        if (secondPartyInfo != null) {
                            name = secondPartyInfo.getName();
                        } else {
                            name = null;
                        }
                    }
                    uthLocal3 = transaction.getUthLocal();
                    if (uthLocal3 != null) {
                        str = "";
                    } else {
                        str = "";
                    }
                    uthLocal4 = transaction.getUthLocal();
                    if (uthLocal4 != null) {
                        strELbhX59K = uthLocal4.mTWLV();
                    } else {
                        strELbhX59K = null;
                    }
                    sFMiYaMK94T.rJCQt16(918828794);
                    if (strELbhX59K == null) {
                        int i314 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                        if (name == null) {
                            str5 = "";
                        } else {
                            str5 = name;
                        }
                        Object[] objArr9 = {str5, str, strIvfTYNl};
                        i35 = 0;
                        strELbhX59K = yse280u.JQAVH.eLbhX59K(i314, objArr9, sFMiYaMK94T, 0);
                    } else {
                        i35 = 0;
                    }
                    str2 = strELbhX59K;
                    sFMiYaMK94T.uYRSwDm();
                    yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                    sFMiYaMK94T.rJCQt16(918838296);
                    if (aNa7XE3 == null) {
                        jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                    } else {
                        jSMxPLer = aNa7XE3.sMxPLer();
                    }
                    long j116 = jSMxPLer;
                    sFMiYaMK94T.uYRSwDm();
                    if (z18) {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    } else {
                        str3 = strIvfTYNl;
                        mY3jR2 = mY3jR;
                        if (z18) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        } else if (z23) {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                        } else {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        }
                    }
                    mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z22) {
                        obj = null;
                        jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    } else {
                        obj = null;
                        jqavhQ1ORKN = mY3jR3;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl9 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j116, null, 2, null));
                    String strAXYSYCVY9 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(918884374);
                    if ((1879048192 & i14) == 536870912) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z25) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.sVizei(onItemClick);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY9 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl9, vVpVRy9, null, false, strAXYSYCVY9, null, (Function0) objSgXstV3, 20, null);
                    sFMiYaMK94T.rJCQt16(918886007);
                    zMTWLV = sFMiYaMK94T.mTWLV(str2);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp9 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY9, false, (Function1) objSgXstV4, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd9 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn9 = n1vNRFSd9.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a17 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn9, mY3jR110.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1113 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp9);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh12 = jqavh2;
                    function0EszJ2B0a = mY3jR111.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a17, mY3jR111.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1113, mY3jR111.dUI84());
                    function2AXYSYCVY = mY3jR111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1113, mY3jR111.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt14 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    float f18 = 16;
                    androidx.compose.ui.JQAVH jqavhQLLw0g9 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(12));
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY9 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd9.ivfTYNl(), mY3jR110.q1ORKN(), sFMiYaMK94T, 54);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1114 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g9);
                    function0EszJ2B0a2 = mY3jR111.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY9, mY3jR111.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1114, mY3jR111.dUI84());
                    function2AXYSYCVY2 = mY3jR111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1114, mY3jR111.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU9 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a17 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                    uthLocal5 = transaction.getUthLocal();
                    if (uthLocal5 != null) {
                        aNa7XERjljd6i = null;
                    } else {
                        aNa7XERjljd6i = null;
                    }
                    sFMiYaMK94T.rJCQt16(-128106902);
                    if (aNa7XERjljd6i == null) {
                        r10 = 0;
                        jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                    } else {
                        r10 = 0;
                        jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a18 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a17, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR110.ivfTYNl(), r10);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1115 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a18);
                    function0EszJ2B0a3 = mY3jR111.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn9, mY3jR111.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp1115, mY3jR111.dUI84());
                    function2AXYSYCVY3 = mY3jR111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E1115, mY3jR111.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    uthLocal6 = transaction.getUthLocal();
                    if (uthLocal6 != null) {
                        str4 = null;
                    } else {
                        str4 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648402336);
                    if (str4 == null) {
                        unit = null;
                    } else {
                        androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY9 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                        uthLocal7 = transaction.getUthLocal();
                        if (uthLocal7 != null) {
                            aNa7XERjljd6i2 = null;
                        } else {
                            aNa7XERjljd6i2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648397195);
                        if (aNa7XERjljd6i2 == null) {
                            jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                        } else {
                            jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                        }
                        long j117 = jSMxPLer3;
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j117, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY9, sFMiYaMK94T, 48, 0, 65528);
                        unit = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648403550);
                    if (unit == null) {
                        uthLocal8 = transaction.getUthLocal();
                        if (uthLocal8 != null) {
                            objQ1ORKN = uthLocal8.q1ORKN();
                        } else {
                            objQ1ORKN = null;
                        }
                        sFMiYaMK94T.rJCQt16(-1648384473);
                        if (objQ1ORKN == null) {
                            unit2 = null;
                        } else {
                            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                            unit2 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-1648385309);
                        if (unit2 == null) {
                            uthLocal9 = transaction.getUthLocal();
                            if (uthLocal9 != null) {
                                numOsx7Pl0E = uthLocal9.osx7Pl0E();
                            } else {
                                numOsx7Pl0E = null;
                            }
                            sFMiYaMK94T.rJCQt16(151179631);
                            if (numOsx7Pl0E != null) {
                                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                                Unit unit117 = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                            Unit unit118 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit119 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhOZ7qYn9 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a18 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd9.oZ7qYn(), mY3jR110.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1116 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn9);
                    function0EszJ2B0a4 = mY3jR111.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a18, mY3jR111.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp1116, mY3jR111.dUI84());
                    function2AXYSYCVY4 = mY3jR111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E1116, mY3jR111.osx7Pl0E());
                    boolean zAreEqual9 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                    sFMiYaMK94T.rJCQt16(-1648332739);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.aNB31q(fjjWA4N);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Function2 function13 = function3;
                    nyeBEo(transaction, i10, str3, z16, zAreEqual9, vVpVRy9, function13, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-211294754);
                    if (z24) {
                        androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function4 = function13;
                    z26 = z24;
                    jqavh3 = jqavh12;
                    z27 = z21;
                    z28 = z22;
                    z29 = z23;
                    aNa7XE4 = aNa7XE3;
                    z30 = z18;
                    z31 = z16;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.UhFXwfhx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ArqY6z.fIz14cTt(transaction, i10, z27, z31, z28, z30, z29, z26, aNa7XE4, onItemClick, function4, jqavh3, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i14 |= 1572864;
            z19 = z14;
            i25 = i13 & 128;
            if (i25 != 0) {
                i14 |= 12582912;
                z20 = z15;
            } else {
                z20 = z15;
                if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z20)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i14 |= i26;
                }
            }
            i27 = i13 & 256;
            if (i27 != 0) {
                i14 |= 100663296;
                aNa7XE2 = aNa7XE;
            } else {
                aNa7XE2 = aNa7XE;
                if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(aNa7XE2)) {
                        i28 = 67108864;
                    } else {
                        i28 = 33554432;
                    }
                    i14 |= i28;
                }
            }
            if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i14 |= 805306368;
            } else if ((i11 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onItemClick)) {
                    i29 = 536870912;
                } else {
                    i29 = 268435456;
                }
                i14 |= i29;
            }
            i30 = 1024 & i13;
            if (i30 != 0) {
                i31 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i32 = i17;
                } else {
                    i32 = 2;
                }
                i31 = i12 | i32;
            } else {
                i31 = i12;
            }
            i33 = 2048 & i13;
            if (i33 != 0) {
                i31 |= 48;
            } else if ((i12 & 48) != 0) {
                if (!sFMiYaMK94T.mTWLV(jqavh)) {
                    i15 = 16;
                }
                i31 |= i15;
            }
            i34 = i31;
            if ((i14 & 306783251) != 306783250) {
                if ((i13 & 4) != 0) {
                    z21 = false;
                } else {
                    z21 = z10;
                }
                if (i16 != 0) {
                    z16 = false;
                }
                if (i19 != 0) {
                    z22 = true;
                } else {
                    z22 = z17;
                }
                if (i21 != 0) {
                    z18 = false;
                }
                if (i23 != 0) {
                    z23 = false;
                } else {
                    z23 = z19;
                }
                if (i25 != 0) {
                    z24 = true;
                } else {
                    z24 = z20;
                }
                if (i27 != 0) {
                    aNa7XE3 = null;
                } else {
                    aNa7XE3 = aNa7XE2;
                }
                if (i30 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i33 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                }
                sFMiYaMK94T.rJCQt16(918811985);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl10 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl10);
                    objSgXstV = fjjWA4NIvfTYNl10;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(918814533);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy10 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                uthLocal = transaction.getUthLocal();
                if (uthLocal != null) {
                    strIvfTYNl = uthLocal.ivfTYNl();
                } else {
                    strIvfTYNl = null;
                }
                if (strIvfTYNl == null) {
                    strIvfTYNl = "";
                }
                uthLocal2 = transaction.getUthLocal();
                if (uthLocal2 != null) {
                    strRjljd6i = uthLocal2.rjljd6i();
                } else {
                    strRjljd6i = null;
                }
                if (strRjljd6i != null) {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                } else {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                }
                uthLocal3 = transaction.getUthLocal();
                if (uthLocal3 != null) {
                    str = "";
                } else {
                    str = "";
                }
                uthLocal4 = transaction.getUthLocal();
                if (uthLocal4 != null) {
                    strELbhX59K = uthLocal4.mTWLV();
                } else {
                    strELbhX59K = null;
                }
                sFMiYaMK94T.rJCQt16(918828794);
                if (strELbhX59K == null) {
                    int i315 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                    if (name == null) {
                        str5 = "";
                    } else {
                        str5 = name;
                    }
                    Object[] objArr10 = {str5, str, strIvfTYNl};
                    i35 = 0;
                    strELbhX59K = yse280u.JQAVH.eLbhX59K(i315, objArr10, sFMiYaMK94T, 0);
                } else {
                    i35 = 0;
                }
                str2 = strELbhX59K;
                sFMiYaMK94T.uYRSwDm();
                yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                sFMiYaMK94T.rJCQt16(918838296);
                if (aNa7XE3 == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                } else {
                    jSMxPLer = aNa7XE3.sMxPLer();
                }
                long j118 = jSMxPLer;
                sFMiYaMK94T.uYRSwDm();
                if (z18) {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                } else {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                }
                mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z22) {
                    obj = null;
                    jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                } else {
                    obj = null;
                    jqavhQ1ORKN = mY3jR3;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl10 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j118, null, 2, null));
                String strAXYSYCVY10 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(918884374);
                if ((1879048192 & i14) == 536870912) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z25) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY10 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl10, vVpVRy10, null, false, strAXYSYCVY10, null, (Function0) objSgXstV3, 20, null);
                sFMiYaMK94T.rJCQt16(918886007);
                zMTWLV = sFMiYaMK94T.mTWLV(str2);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp10 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY10, false, (Function1) objSgXstV4, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd10 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn10 = n1vNRFSd10.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a19 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn10, mY3jR112.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp10);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh13 = jqavh2;
                function0EszJ2B0a = mY3jR113.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a19, mY3jR113.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1117, mY3jR113.dUI84());
                function2AXYSYCVY = mY3jR113.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1117, mY3jR113.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt15 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                float f19 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g10 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f19), fxz8mb.GU39Hcg.qLLw0g(12));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY10 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd10.ivfTYNl(), mY3jR112.q1ORKN(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g10);
                function0EszJ2B0a2 = mY3jR113.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY10, mY3jR113.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1118, mY3jR113.dUI84());
                function2AXYSYCVY2 = mY3jR113.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1118, mY3jR113.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU10 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a19 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                uthLocal5 = transaction.getUthLocal();
                if (uthLocal5 != null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = null;
                }
                sFMiYaMK94T.rJCQt16(-128106902);
                if (aNa7XERjljd6i == null) {
                    r10 = 0;
                    jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                } else {
                    r10 = 0;
                    jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a110 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a19, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR112.ivfTYNl(), r10);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1119 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a110);
                function0EszJ2B0a3 = mY3jR113.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn10, mY3jR113.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp1119, mY3jR113.dUI84());
                function2AXYSYCVY3 = mY3jR113.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E1119, mY3jR113.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS10 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                uthLocal6 = transaction.getUthLocal();
                if (uthLocal6 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                sFMiYaMK94T.rJCQt16(-1648402336);
                if (str4 == null) {
                    unit = null;
                } else {
                    androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY10 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    uthLocal7 = transaction.getUthLocal();
                    if (uthLocal7 != null) {
                        aNa7XERjljd6i2 = null;
                    } else {
                        aNa7XERjljd6i2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648397195);
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                    } else {
                        jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                    }
                    long j119 = jSMxPLer3;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j119, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY10, sFMiYaMK94T, 48, 0, 65528);
                    unit = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1648403550);
                if (unit == null) {
                    uthLocal8 = transaction.getUthLocal();
                    if (uthLocal8 != null) {
                        objQ1ORKN = uthLocal8.q1ORKN();
                    } else {
                        objQ1ORKN = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648384473);
                    if (objQ1ORKN == null) {
                        unit2 = null;
                    } else {
                        com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                        unit2 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648385309);
                    if (unit2 == null) {
                        uthLocal9 = transaction.getUthLocal();
                        if (uthLocal9 != null) {
                            numOsx7Pl0E = uthLocal9.osx7Pl0E();
                        } else {
                            numOsx7Pl0E = null;
                        }
                        sFMiYaMK94T.rJCQt16(151179631);
                        if (numOsx7Pl0E != null) {
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit1110 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit1111 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit1112 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhOZ7qYn10 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f19), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a110 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd10.oZ7qYn(), mY3jR112.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11110 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn10);
                function0EszJ2B0a4 = mY3jR113.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a110, mY3jR113.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp11110, mY3jR113.dUI84());
                function2AXYSYCVY4 = mY3jR113.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E11110, mY3jR113.osx7Pl0E());
                boolean zAreEqual10 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                sFMiYaMK94T.rJCQt16(-1648332739);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.aNB31q(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                Function2 function14 = function3;
                nyeBEo(transaction, i10, str3, z16, zAreEqual10, vVpVRy10, function14, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-211294754);
                if (z24) {
                    androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function14;
                z26 = z24;
                jqavh3 = jqavh13;
                z27 = z21;
                z28 = z22;
                z29 = z23;
                aNa7XE4 = aNa7XE3;
                z30 = z18;
                z31 = z16;
            } else {
                if ((i13 & 4) != 0) {
                    z21 = false;
                } else {
                    z21 = z10;
                }
                if (i16 != 0) {
                    z16 = false;
                }
                if (i19 != 0) {
                    z22 = true;
                } else {
                    z22 = z17;
                }
                if (i21 != 0) {
                    z18 = false;
                }
                if (i23 != 0) {
                    z23 = false;
                } else {
                    z23 = z19;
                }
                if (i25 != 0) {
                    z24 = true;
                } else {
                    z24 = z20;
                }
                if (i27 != 0) {
                    aNa7XE3 = null;
                } else {
                    aNa7XE3 = aNa7XE2;
                }
                if (i30 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i33 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                }
                sFMiYaMK94T.rJCQt16(918811985);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl11 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl11);
                    objSgXstV = fjjWA4NIvfTYNl11;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(918814533);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy11 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                uthLocal = transaction.getUthLocal();
                if (uthLocal != null) {
                    strIvfTYNl = uthLocal.ivfTYNl();
                } else {
                    strIvfTYNl = null;
                }
                if (strIvfTYNl == null) {
                    strIvfTYNl = "";
                }
                uthLocal2 = transaction.getUthLocal();
                if (uthLocal2 != null) {
                    strRjljd6i = uthLocal2.rjljd6i();
                } else {
                    strRjljd6i = null;
                }
                if (strRjljd6i != null) {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                } else {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                }
                uthLocal3 = transaction.getUthLocal();
                if (uthLocal3 != null) {
                    str = "";
                } else {
                    str = "";
                }
                uthLocal4 = transaction.getUthLocal();
                if (uthLocal4 != null) {
                    strELbhX59K = uthLocal4.mTWLV();
                } else {
                    strELbhX59K = null;
                }
                sFMiYaMK94T.rJCQt16(918828794);
                if (strELbhX59K == null) {
                    int i316 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                    if (name == null) {
                        str5 = "";
                    } else {
                        str5 = name;
                    }
                    Object[] objArr11 = {str5, str, strIvfTYNl};
                    i35 = 0;
                    strELbhX59K = yse280u.JQAVH.eLbhX59K(i316, objArr11, sFMiYaMK94T, 0);
                } else {
                    i35 = 0;
                }
                str2 = strELbhX59K;
                sFMiYaMK94T.uYRSwDm();
                yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                sFMiYaMK94T.rJCQt16(918838296);
                if (aNa7XE3 == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                } else {
                    jSMxPLer = aNa7XE3.sMxPLer();
                }
                long j1110 = jSMxPLer;
                sFMiYaMK94T.uYRSwDm();
                if (z18) {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                } else {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                }
                mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z22) {
                    obj = null;
                    jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                } else {
                    obj = null;
                    jqavhQ1ORKN = mY3jR3;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl11 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j1110, null, 2, null));
                String strAXYSYCVY11 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(918884374);
                if ((1879048192 & i14) == 536870912) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z25) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY11 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl11, vVpVRy11, null, false, strAXYSYCVY11, null, (Function0) objSgXstV3, 20, null);
                sFMiYaMK94T.rJCQt16(918886007);
                zMTWLV = sFMiYaMK94T.mTWLV(str2);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY11, false, (Function1) objSgXstV4, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd11 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn11 = n1vNRFSd11.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR114 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a111 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn11, mY3jR114.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11111 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh14 = jqavh2;
                function0EszJ2B0a = mY3jR115.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a111, mY3jR115.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11111, mY3jR115.dUI84());
                function2AXYSYCVY = mY3jR115.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11111, mY3jR115.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt16 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                float f110 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g11 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f110), fxz8mb.GU39Hcg.qLLw0g(12));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY11 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd11.ivfTYNl(), mY3jR114.q1ORKN(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11112 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g11);
                function0EszJ2B0a2 = mY3jR115.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY11, mY3jR115.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11112, mY3jR115.dUI84());
                function2AXYSYCVY2 = mY3jR115.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11112, mY3jR115.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU11 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a111 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                uthLocal5 = transaction.getUthLocal();
                if (uthLocal5 != null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = null;
                }
                sFMiYaMK94T.rJCQt16(-128106902);
                if (aNa7XERjljd6i == null) {
                    r10 = 0;
                    jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                } else {
                    r10 = 0;
                    jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a112 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a111, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR114.ivfTYNl(), r10);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11113 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a112);
                function0EszJ2B0a3 = mY3jR115.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn11, mY3jR115.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11113, mY3jR115.dUI84());
                function2AXYSYCVY3 = mY3jR115.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11113, mY3jR115.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS11 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                uthLocal6 = transaction.getUthLocal();
                if (uthLocal6 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                sFMiYaMK94T.rJCQt16(-1648402336);
                if (str4 == null) {
                    unit = null;
                } else {
                    androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY11 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    uthLocal7 = transaction.getUthLocal();
                    if (uthLocal7 != null) {
                        aNa7XERjljd6i2 = null;
                    } else {
                        aNa7XERjljd6i2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648397195);
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                    } else {
                        jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                    }
                    long j1111 = jSMxPLer3;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j1111, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY11, sFMiYaMK94T, 48, 0, 65528);
                    unit = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1648403550);
                if (unit == null) {
                    uthLocal8 = transaction.getUthLocal();
                    if (uthLocal8 != null) {
                        objQ1ORKN = uthLocal8.q1ORKN();
                    } else {
                        objQ1ORKN = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648384473);
                    if (objQ1ORKN == null) {
                        unit2 = null;
                    } else {
                        com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                        unit2 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648385309);
                    if (unit2 == null) {
                        uthLocal9 = transaction.getUthLocal();
                        if (uthLocal9 != null) {
                            numOsx7Pl0E = uthLocal9.osx7Pl0E();
                        } else {
                            numOsx7Pl0E = null;
                        }
                        sFMiYaMK94T.rJCQt16(151179631);
                        if (numOsx7Pl0E != null) {
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit1113 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit1114 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit1115 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhOZ7qYn11 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f110), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a112 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd11.oZ7qYn(), mY3jR114.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11114 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn11);
                function0EszJ2B0a4 = mY3jR115.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a112, mY3jR115.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp11114, mY3jR115.dUI84());
                function2AXYSYCVY4 = mY3jR115.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E11114, mY3jR115.osx7Pl0E());
                boolean zAreEqual11 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                sFMiYaMK94T.rJCQt16(-1648332739);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.aNB31q(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                Function2 function15 = function3;
                nyeBEo(transaction, i10, str3, z16, zAreEqual11, vVpVRy11, function15, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-211294754);
                if (z24) {
                    androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function15;
                z26 = z24;
                jqavh3 = jqavh14;
                z27 = z21;
                z28 = z22;
                z29 = z23;
                aNa7XE4 = aNa7XE3;
                z30 = z18;
                z31 = z16;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.UhFXwfhx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ArqY6z.fIz14cTt(transaction, i10, z27, z31, z28, z30, z29, z26, aNa7XE4, onItemClick, function4, jqavh3, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i14 |= 24576;
        z17 = z12;
        i21 = i13 & 32;
        if (i21 != 0) {
            i14 |= 196608;
            z18 = z13;
        } else {
            z18 = z13;
            if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.rtsRj(z18)) {
                    i22 = 131072;
                } else {
                    i22 = 65536;
                }
                i14 |= i22;
            }
        }
        i23 = i13 & 64;
        if (i23 != 0) {
            if ((i11 & 1572864) == 0) {
                z19 = z14;
                if (sFMiYaMK94T.rtsRj(z19)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i14 |= i24;
            }
            i25 = i13 & 128;
            if (i25 != 0) {
                i14 |= 12582912;
                z20 = z15;
            } else {
                z20 = z15;
                if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z20)) {
                        i26 = 8388608;
                    } else {
                        i26 = 4194304;
                    }
                    i14 |= i26;
                }
            }
            i27 = i13 & 256;
            if (i27 != 0) {
                i14 |= 100663296;
                aNa7XE2 = aNa7XE;
            } else {
                aNa7XE2 = aNa7XE;
                if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(aNa7XE2)) {
                        i28 = 67108864;
                    } else {
                        i28 = 33554432;
                    }
                    i14 |= i28;
                }
            }
            if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i14 |= 805306368;
            } else if ((i11 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onItemClick)) {
                    i29 = 536870912;
                } else {
                    i29 = 268435456;
                }
                i14 |= i29;
            }
            i30 = 1024 & i13;
            if (i30 != 0) {
                i31 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i32 = i17;
                } else {
                    i32 = 2;
                }
                i31 = i12 | i32;
            } else {
                i31 = i12;
            }
            i33 = 2048 & i13;
            if (i33 != 0) {
                i31 |= 48;
            } else if ((i12 & 48) != 0) {
                if (!sFMiYaMK94T.mTWLV(jqavh)) {
                    i15 = 16;
                }
                i31 |= i15;
            }
            i34 = i31;
            if ((i14 & 306783251) != 306783250) {
                if ((i13 & 4) != 0) {
                    z21 = false;
                } else {
                    z21 = z10;
                }
                if (i16 != 0) {
                    z16 = false;
                }
                if (i19 != 0) {
                    z22 = true;
                } else {
                    z22 = z17;
                }
                if (i21 != 0) {
                    z18 = false;
                }
                if (i23 != 0) {
                    z23 = false;
                } else {
                    z23 = z19;
                }
                if (i25 != 0) {
                    z24 = true;
                } else {
                    z24 = z20;
                }
                if (i27 != 0) {
                    aNa7XE3 = null;
                } else {
                    aNa7XE3 = aNa7XE2;
                }
                if (i30 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i33 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                }
                sFMiYaMK94T.rJCQt16(918811985);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl12 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl12);
                    objSgXstV = fjjWA4NIvfTYNl12;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(918814533);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy12 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                uthLocal = transaction.getUthLocal();
                if (uthLocal != null) {
                    strIvfTYNl = uthLocal.ivfTYNl();
                } else {
                    strIvfTYNl = null;
                }
                if (strIvfTYNl == null) {
                    strIvfTYNl = "";
                }
                uthLocal2 = transaction.getUthLocal();
                if (uthLocal2 != null) {
                    strRjljd6i = uthLocal2.rjljd6i();
                } else {
                    strRjljd6i = null;
                }
                if (strRjljd6i != null) {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                } else {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                }
                uthLocal3 = transaction.getUthLocal();
                if (uthLocal3 != null) {
                    str = "";
                } else {
                    str = "";
                }
                uthLocal4 = transaction.getUthLocal();
                if (uthLocal4 != null) {
                    strELbhX59K = uthLocal4.mTWLV();
                } else {
                    strELbhX59K = null;
                }
                sFMiYaMK94T.rJCQt16(918828794);
                if (strELbhX59K == null) {
                    int i317 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                    if (name == null) {
                        str5 = "";
                    } else {
                        str5 = name;
                    }
                    Object[] objArr12 = {str5, str, strIvfTYNl};
                    i35 = 0;
                    strELbhX59K = yse280u.JQAVH.eLbhX59K(i317, objArr12, sFMiYaMK94T, 0);
                } else {
                    i35 = 0;
                }
                str2 = strELbhX59K;
                sFMiYaMK94T.uYRSwDm();
                yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                sFMiYaMK94T.rJCQt16(918838296);
                if (aNa7XE3 == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                } else {
                    jSMxPLer = aNa7XE3.sMxPLer();
                }
                long j1112 = jSMxPLer;
                sFMiYaMK94T.uYRSwDm();
                if (z18) {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                } else {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                }
                mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z22) {
                    obj = null;
                    jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                } else {
                    obj = null;
                    jqavhQ1ORKN = mY3jR3;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl12 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j1112, null, 2, null));
                String strAXYSYCVY12 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(918884374);
                if ((1879048192 & i14) == 536870912) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z25) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY12 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl12, vVpVRy12, null, false, strAXYSYCVY12, null, (Function0) objSgXstV3, 20, null);
                sFMiYaMK94T.rJCQt16(918886007);
                zMTWLV = sFMiYaMK94T.mTWLV(str2);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp12 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY12, false, (Function1) objSgXstV4, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd12 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn12 = n1vNRFSd12.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a113 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn12, mY3jR116.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11115 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp12);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh15 = jqavh2;
                function0EszJ2B0a = mY3jR117.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a113, mY3jR117.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11115, mY3jR117.dUI84());
                function2AXYSYCVY = mY3jR117.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11115, mY3jR117.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt17 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                float f111 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g12 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f111), fxz8mb.GU39Hcg.qLLw0g(12));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY12 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd12.ivfTYNl(), mY3jR116.q1ORKN(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11116 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g12);
                function0EszJ2B0a2 = mY3jR117.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY12, mY3jR117.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11116, mY3jR117.dUI84());
                function2AXYSYCVY2 = mY3jR117.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11116, mY3jR117.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU12 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a113 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                uthLocal5 = transaction.getUthLocal();
                if (uthLocal5 != null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = null;
                }
                sFMiYaMK94T.rJCQt16(-128106902);
                if (aNa7XERjljd6i == null) {
                    r10 = 0;
                    jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                } else {
                    r10 = 0;
                    jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a114 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a113, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR116.ivfTYNl(), r10);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a114);
                function0EszJ2B0a3 = mY3jR117.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn12, mY3jR117.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11117, mY3jR117.dUI84());
                function2AXYSYCVY3 = mY3jR117.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11117, mY3jR117.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS12 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                uthLocal6 = transaction.getUthLocal();
                if (uthLocal6 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                sFMiYaMK94T.rJCQt16(-1648402336);
                if (str4 == null) {
                    unit = null;
                } else {
                    androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY12 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    uthLocal7 = transaction.getUthLocal();
                    if (uthLocal7 != null) {
                        aNa7XERjljd6i2 = null;
                    } else {
                        aNa7XERjljd6i2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648397195);
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                    } else {
                        jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                    }
                    long j1113 = jSMxPLer3;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j1113, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY12, sFMiYaMK94T, 48, 0, 65528);
                    unit = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1648403550);
                if (unit == null) {
                    uthLocal8 = transaction.getUthLocal();
                    if (uthLocal8 != null) {
                        objQ1ORKN = uthLocal8.q1ORKN();
                    } else {
                        objQ1ORKN = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648384473);
                    if (objQ1ORKN == null) {
                        unit2 = null;
                    } else {
                        com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                        unit2 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648385309);
                    if (unit2 == null) {
                        uthLocal9 = transaction.getUthLocal();
                        if (uthLocal9 != null) {
                            numOsx7Pl0E = uthLocal9.osx7Pl0E();
                        } else {
                            numOsx7Pl0E = null;
                        }
                        sFMiYaMK94T.rJCQt16(151179631);
                        if (numOsx7Pl0E != null) {
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit1116 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit1117 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit1118 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhOZ7qYn12 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f111), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a114 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd12.oZ7qYn(), mY3jR116.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn12);
                function0EszJ2B0a4 = mY3jR117.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a114, mY3jR117.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp11118, mY3jR117.dUI84());
                function2AXYSYCVY4 = mY3jR117.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E11118, mY3jR117.osx7Pl0E());
                boolean zAreEqual12 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                sFMiYaMK94T.rJCQt16(-1648332739);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.aNB31q(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                Function2 function16 = function3;
                nyeBEo(transaction, i10, str3, z16, zAreEqual12, vVpVRy12, function16, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-211294754);
                if (z24) {
                    androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function16;
                z26 = z24;
                jqavh3 = jqavh15;
                z27 = z21;
                z28 = z22;
                z29 = z23;
                aNa7XE4 = aNa7XE3;
                z30 = z18;
                z31 = z16;
            } else {
                if ((i13 & 4) != 0) {
                    z21 = false;
                } else {
                    z21 = z10;
                }
                if (i16 != 0) {
                    z16 = false;
                }
                if (i19 != 0) {
                    z22 = true;
                } else {
                    z22 = z17;
                }
                if (i21 != 0) {
                    z18 = false;
                }
                if (i23 != 0) {
                    z23 = false;
                } else {
                    z23 = z19;
                }
                if (i25 != 0) {
                    z24 = true;
                } else {
                    z24 = z20;
                }
                if (i27 != 0) {
                    aNa7XE3 = null;
                } else {
                    aNa7XE3 = aNa7XE2;
                }
                if (i30 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i33 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
                }
                sFMiYaMK94T.rJCQt16(918811985);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl13 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl13);
                    objSgXstV = fjjWA4NIvfTYNl13;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(918814533);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy13 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
                uthLocal = transaction.getUthLocal();
                if (uthLocal != null) {
                    strIvfTYNl = uthLocal.ivfTYNl();
                } else {
                    strIvfTYNl = null;
                }
                if (strIvfTYNl == null) {
                    strIvfTYNl = "";
                }
                uthLocal2 = transaction.getUthLocal();
                if (uthLocal2 != null) {
                    strRjljd6i = uthLocal2.rjljd6i();
                } else {
                    strRjljd6i = null;
                }
                if (strRjljd6i != null) {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                } else {
                    secondPartyInfo = transaction.getSecondPartyInfo();
                    if (secondPartyInfo != null) {
                        name = secondPartyInfo.getName();
                    } else {
                        name = null;
                    }
                }
                uthLocal3 = transaction.getUthLocal();
                if (uthLocal3 != null) {
                    str = "";
                } else {
                    str = "";
                }
                uthLocal4 = transaction.getUthLocal();
                if (uthLocal4 != null) {
                    strELbhX59K = uthLocal4.mTWLV();
                } else {
                    strELbhX59K = null;
                }
                sFMiYaMK94T.rJCQt16(918828794);
                if (strELbhX59K == null) {
                    int i318 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                    if (name == null) {
                        str5 = "";
                    } else {
                        str5 = name;
                    }
                    Object[] objArr13 = {str5, str, strIvfTYNl};
                    i35 = 0;
                    strELbhX59K = yse280u.JQAVH.eLbhX59K(i318, objArr13, sFMiYaMK94T, 0);
                } else {
                    i35 = 0;
                }
                str2 = strELbhX59K;
                sFMiYaMK94T.uYRSwDm();
                yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
                sFMiYaMK94T.rJCQt16(918838296);
                if (aNa7XE3 == null) {
                    jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
                } else {
                    jSMxPLer = aNa7XE3.sMxPLer();
                }
                long j1114 = jSMxPLer;
                sFMiYaMK94T.uYRSwDm();
                if (z18) {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                } else {
                    str3 = strIvfTYNl;
                    mY3jR2 = mY3jR;
                    if (z18) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                    } else if (z23) {
                        h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                }
                mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z22) {
                    obj = null;
                    jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                } else {
                    obj = null;
                    jqavhQ1ORKN = mY3jR3;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl13 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j1114, null, 2, null));
                String strAXYSYCVY13 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(918884374);
                if ((1879048192 & i14) == 536870912) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z25) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.sVizei(onItemClick);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY13 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl13, vVpVRy13, null, false, strAXYSYCVY13, null, (Function0) objSgXstV3, 20, null);
                sFMiYaMK94T.rJCQt16(918886007);
                zMTWLV = sFMiYaMK94T.mTWLV(str2);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp13 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY13, false, (Function1) objSgXstV4, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd13 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn13 = n1vNRFSd13.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR118 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a115 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn13, mY3jR118.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11119 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp13);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh16 = jqavh2;
                function0EszJ2B0a = mY3jR119.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a115, mY3jR119.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11119, mY3jR119.dUI84());
                function2AXYSYCVY = mY3jR119.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11119, mY3jR119.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt18 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                float f112 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g13 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f112), fxz8mb.GU39Hcg.qLLw0g(12));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY13 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd13.ivfTYNl(), mY3jR118.q1ORKN(), sFMiYaMK94T, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111110 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g13);
                function0EszJ2B0a2 = mY3jR119.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY13, mY3jR119.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111110, mY3jR119.dUI84());
                function2AXYSYCVY2 = mY3jR119.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111110, mY3jR119.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU13 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a115 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
                uthLocal5 = transaction.getUthLocal();
                if (uthLocal5 != null) {
                    aNa7XERjljd6i = null;
                } else {
                    aNa7XERjljd6i = null;
                }
                sFMiYaMK94T.rJCQt16(-128106902);
                if (aNa7XERjljd6i == null) {
                    r10 = 0;
                    jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
                } else {
                    r10 = 0;
                    jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a116 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a115, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR118.ivfTYNl(), r10);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111111 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a116);
                function0EszJ2B0a3 = mY3jR119.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn13, mY3jR119.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp111111, mY3jR119.dUI84());
                function2AXYSYCVY3 = mY3jR119.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E111111, mY3jR119.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS13 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                uthLocal6 = transaction.getUthLocal();
                if (uthLocal6 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                sFMiYaMK94T.rJCQt16(-1648402336);
                if (str4 == null) {
                    unit = null;
                } else {
                    androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY13 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                    uthLocal7 = transaction.getUthLocal();
                    if (uthLocal7 != null) {
                        aNa7XERjljd6i2 = null;
                    } else {
                        aNa7XERjljd6i2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648397195);
                    if (aNa7XERjljd6i2 == null) {
                        jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                    } else {
                        jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                    }
                    long j1115 = jSMxPLer3;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j1115, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY13, sFMiYaMK94T, 48, 0, 65528);
                    unit = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1648403550);
                if (unit == null) {
                    uthLocal8 = transaction.getUthLocal();
                    if (uthLocal8 != null) {
                        objQ1ORKN = uthLocal8.q1ORKN();
                    } else {
                        objQ1ORKN = null;
                    }
                    sFMiYaMK94T.rJCQt16(-1648384473);
                    if (objQ1ORKN == null) {
                        unit2 = null;
                    } else {
                        com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                        unit2 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1648385309);
                    if (unit2 == null) {
                        uthLocal9 = transaction.getUthLocal();
                        if (uthLocal9 != null) {
                            numOsx7Pl0E = uthLocal9.osx7Pl0E();
                        } else {
                            numOsx7Pl0E = null;
                        }
                        sFMiYaMK94T.rJCQt16(151179631);
                        if (numOsx7Pl0E != null) {
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                            Unit unit1119 = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit11110 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit11111 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhOZ7qYn13 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f112), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a116 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd13.oZ7qYn(), mY3jR118.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111112 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn13);
                function0EszJ2B0a4 = mY3jR119.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a116, mY3jR119.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp111112, mY3jR119.dUI84());
                function2AXYSYCVY4 = mY3jR119.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E111112, mY3jR119.osx7Pl0E());
                boolean zAreEqual13 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
                sFMiYaMK94T.rJCQt16(-1648332739);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                    objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.aNB31q(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                Function2 function17 = function3;
                nyeBEo(transaction, i10, str3, z16, zAreEqual13, vVpVRy13, function17, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(-211294754);
                if (z24) {
                    androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function4 = function17;
                z26 = z24;
                jqavh3 = jqavh16;
                z27 = z21;
                z28 = z22;
                z29 = z23;
                aNa7XE4 = aNa7XE3;
                z30 = z18;
                z31 = z16;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.UhFXwfhx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ArqY6z.fIz14cTt(transaction, i10, z27, z31, z28, z30, z29, z26, aNa7XE4, onItemClick, function4, jqavh3, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i14 |= 1572864;
        z19 = z14;
        i25 = i13 & 128;
        if (i25 != 0) {
            i14 |= 12582912;
            z20 = z15;
        } else {
            z20 = z15;
            if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.rtsRj(z20)) {
                    i26 = 8388608;
                } else {
                    i26 = 4194304;
                }
                i14 |= i26;
            }
        }
        i27 = i13 & 256;
        if (i27 != 0) {
            i14 |= 100663296;
            aNa7XE2 = aNa7XE;
        } else {
            aNa7XE2 = aNa7XE;
            if ((i11 & 100663296) == 0) {
                if (sFMiYaMK94T.mTWLV(aNa7XE2)) {
                    i28 = 67108864;
                } else {
                    i28 = 33554432;
                }
                i14 |= i28;
            }
        }
        if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            i14 |= 805306368;
        } else if ((i11 & 805306368) == 0) {
            if (sFMiYaMK94T.aNB31q(onItemClick)) {
                i29 = 536870912;
            } else {
                i29 = 268435456;
            }
            i14 |= i29;
        }
        i30 = 1024 & i13;
        if (i30 != 0) {
            i31 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            if (sFMiYaMK94T.aNB31q(function2)) {
                i32 = i17;
            } else {
                i32 = 2;
            }
            i31 = i12 | i32;
        } else {
            i31 = i12;
        }
        i33 = 2048 & i13;
        if (i33 != 0) {
            i31 |= 48;
        } else if ((i12 & 48) != 0) {
            if (!sFMiYaMK94T.mTWLV(jqavh)) {
                i15 = 16;
            }
            i31 |= i15;
        }
        i34 = i31;
        if ((i14 & 306783251) != 306783250) {
            if ((i13 & 4) != 0) {
                z21 = false;
            } else {
                z21 = z10;
            }
            if (i16 != 0) {
                z16 = false;
            }
            if (i19 != 0) {
                z22 = true;
            } else {
                z22 = z17;
            }
            if (i21 != 0) {
                z18 = false;
            }
            if (i23 != 0) {
                z23 = false;
            } else {
                z23 = z19;
            }
            if (i25 != 0) {
                z24 = true;
            } else {
                z24 = z20;
            }
            if (i27 != 0) {
                aNa7XE3 = null;
            } else {
                aNa7XE3 = aNa7XE2;
            }
            if (i30 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (i33 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
            }
            sFMiYaMK94T.rJCQt16(918811985);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl14 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl14);
                objSgXstV = fjjWA4NIvfTYNl14;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(918814533);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy14 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
            uthLocal = transaction.getUthLocal();
            if (uthLocal != null) {
                strIvfTYNl = uthLocal.ivfTYNl();
            } else {
                strIvfTYNl = null;
            }
            if (strIvfTYNl == null) {
                strIvfTYNl = "";
            }
            uthLocal2 = transaction.getUthLocal();
            if (uthLocal2 != null) {
                strRjljd6i = uthLocal2.rjljd6i();
            } else {
                strRjljd6i = null;
            }
            if (strRjljd6i != null) {
                secondPartyInfo = transaction.getSecondPartyInfo();
                if (secondPartyInfo != null) {
                    name = secondPartyInfo.getName();
                } else {
                    name = null;
                }
            } else {
                secondPartyInfo = transaction.getSecondPartyInfo();
                if (secondPartyInfo != null) {
                    name = secondPartyInfo.getName();
                } else {
                    name = null;
                }
            }
            uthLocal3 = transaction.getUthLocal();
            if (uthLocal3 != null) {
                str = "";
            } else {
                str = "";
            }
            uthLocal4 = transaction.getUthLocal();
            if (uthLocal4 != null) {
                strELbhX59K = uthLocal4.mTWLV();
            } else {
                strELbhX59K = null;
            }
            sFMiYaMK94T.rJCQt16(918828794);
            if (strELbhX59K == null) {
                int i319 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                if (name == null) {
                    str5 = "";
                } else {
                    str5 = name;
                }
                Object[] objArr14 = {str5, str, strIvfTYNl};
                i35 = 0;
                strELbhX59K = yse280u.JQAVH.eLbhX59K(i319, objArr14, sFMiYaMK94T, 0);
            } else {
                i35 = 0;
            }
            str2 = strELbhX59K;
            sFMiYaMK94T.uYRSwDm();
            yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
            sFMiYaMK94T.rJCQt16(918838296);
            if (aNa7XE3 == null) {
                jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
            } else {
                jSMxPLer = aNa7XE3.sMxPLer();
            }
            long j1116 = jSMxPLer;
            sFMiYaMK94T.uYRSwDm();
            if (z18) {
                str3 = strIvfTYNl;
                mY3jR2 = mY3jR;
                if (z18) {
                    h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                } else if (z23) {
                    h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
            } else {
                str3 = strIvfTYNl;
                mY3jR2 = mY3jR;
                if (z18) {
                    h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                } else if (z23) {
                    h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
            }
            mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            if (z22) {
                obj = null;
                jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
            } else {
                obj = null;
                jqavhQ1ORKN = mY3jR3;
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl14 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j1116, null, 2, null));
            String strAXYSYCVY14 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(918884374);
            if ((1879048192 & i14) == 536870912) {
                z25 = true;
            } else {
                z25 = false;
            }
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z25) {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.sVizei(onItemClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.sVizei(onItemClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY14 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl14, vVpVRy14, null, false, strAXYSYCVY14, null, (Function0) objSgXstV3, 20, null);
            sFMiYaMK94T.rJCQt16(918886007);
            zMTWLV = sFMiYaMK94T.mTWLV(str2);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp14 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY14, false, (Function1) objSgXstV4, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd14 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn14 = n1vNRFSd14.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a117 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn14, mY3jR1110.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111113 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp14);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111 = androidx.compose.ui.node.W7Cnq5.dUI84;
            androidx.compose.ui.JQAVH jqavh17 = jqavh2;
            function0EszJ2B0a = mY3jR1111.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a117, mY3jR1111.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111113, mY3jR1111.dUI84());
            function2AXYSYCVY = mY3jR1111.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111113, mY3jR1111.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt19 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            float f113 = 16;
            androidx.compose.ui.JQAVH jqavhQLLw0g14 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f113), fxz8mb.GU39Hcg.qLLw0g(12));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY14 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd14.ivfTYNl(), mY3jR1110.q1ORKN(), sFMiYaMK94T, 54);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111114 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g14);
            function0EszJ2B0a2 = mY3jR1111.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY14, mY3jR1111.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111114, mY3jR1111.dUI84());
            function2AXYSYCVY2 = mY3jR1111.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111114, mY3jR1111.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU14 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a117 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
            uthLocal5 = transaction.getUthLocal();
            if (uthLocal5 != null) {
                aNa7XERjljd6i = null;
            } else {
                aNa7XERjljd6i = null;
            }
            sFMiYaMK94T.rJCQt16(-128106902);
            if (aNa7XERjljd6i == null) {
                r10 = 0;
                jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
            } else {
                r10 = 0;
                jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a118 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a117, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1110.ivfTYNl(), r10);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111115 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a118);
            function0EszJ2B0a3 = mY3jR1111.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn14, mY3jR1111.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp111115, mY3jR1111.dUI84());
            function2AXYSYCVY3 = mY3jR1111.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E111115, mY3jR1111.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS14 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            uthLocal6 = transaction.getUthLocal();
            if (uthLocal6 != null) {
                str4 = null;
            } else {
                str4 = null;
            }
            sFMiYaMK94T.rJCQt16(-1648402336);
            if (str4 == null) {
                unit = null;
            } else {
                androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY14 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                uthLocal7 = transaction.getUthLocal();
                if (uthLocal7 != null) {
                    aNa7XERjljd6i2 = null;
                } else {
                    aNa7XERjljd6i2 = null;
                }
                sFMiYaMK94T.rJCQt16(-1648397195);
                if (aNa7XERjljd6i2 == null) {
                    jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                } else {
                    jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                }
                long j1117 = jSMxPLer3;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j1117, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY14, sFMiYaMK94T, 48, 0, 65528);
                unit = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1648403550);
            if (unit == null) {
                uthLocal8 = transaction.getUthLocal();
                if (uthLocal8 != null) {
                    objQ1ORKN = uthLocal8.q1ORKN();
                } else {
                    objQ1ORKN = null;
                }
                sFMiYaMK94T.rJCQt16(-1648384473);
                if (objQ1ORKN == null) {
                    unit2 = null;
                } else {
                    com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                    unit2 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1648385309);
                if (unit2 == null) {
                    uthLocal9 = transaction.getUthLocal();
                    if (uthLocal9 != null) {
                        numOsx7Pl0E = uthLocal9.osx7Pl0E();
                    } else {
                        numOsx7Pl0E = null;
                    }
                    sFMiYaMK94T.rJCQt16(151179631);
                    if (numOsx7Pl0E != null) {
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                        Unit unit11112 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit11113 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                Unit unit11114 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhOZ7qYn14 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f113), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a118 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd14.oZ7qYn(), mY3jR1110.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111116 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn14);
            function0EszJ2B0a4 = mY3jR1111.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a118, mY3jR1111.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp111116, mY3jR1111.dUI84());
            function2AXYSYCVY4 = mY3jR1111.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E111116, mY3jR1111.osx7Pl0E());
            boolean zAreEqual14 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
            sFMiYaMK94T.rJCQt16(-1648332739);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.aNB31q(fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            Function2 function18 = function3;
            nyeBEo(transaction, i10, str3, z16, zAreEqual14, vVpVRy14, function18, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(-211294754);
            if (z24) {
                androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function18;
            z26 = z24;
            jqavh3 = jqavh17;
            z27 = z21;
            z28 = z22;
            z29 = z23;
            aNa7XE4 = aNa7XE3;
            z30 = z18;
            z31 = z16;
        } else {
            if ((i13 & 4) != 0) {
                z21 = false;
            } else {
                z21 = z10;
            }
            if (i16 != 0) {
                z16 = false;
            }
            if (i19 != 0) {
                z22 = true;
            } else {
                z22 = z17;
            }
            if (i21 != 0) {
                z18 = false;
            }
            if (i23 != 0) {
                z23 = false;
            } else {
                z23 = z19;
            }
            if (i25 != 0) {
                z24 = true;
            } else {
                z24 = z20;
            }
            if (i27 != 0) {
                aNa7XE3 = null;
            } else {
                aNa7XE3 = aNa7XE2;
            }
            if (i30 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (i33 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2068700690, i14, i34, "net.one97.paytm.passbook.common.compose.TransactionItem (TransactionItemCompose.kt:69)");
            }
            sFMiYaMK94T.rJCQt16(918811985);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl15 = AWBQ0Hz.ivfTYNl(transaction.getMaskAmount(), null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl15);
                objSgXstV = fjjWA4NIvfTYNl15;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(918814533);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy15 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
            uthLocal = transaction.getUthLocal();
            if (uthLocal != null) {
                strIvfTYNl = uthLocal.ivfTYNl();
            } else {
                strIvfTYNl = null;
            }
            if (strIvfTYNl == null) {
                strIvfTYNl = "";
            }
            uthLocal2 = transaction.getUthLocal();
            if (uthLocal2 != null) {
                strRjljd6i = uthLocal2.rjljd6i();
            } else {
                strRjljd6i = null;
            }
            if (strRjljd6i != null) {
                secondPartyInfo = transaction.getSecondPartyInfo();
                if (secondPartyInfo != null) {
                    name = secondPartyInfo.getName();
                } else {
                    name = null;
                }
            } else {
                secondPartyInfo = transaction.getSecondPartyInfo();
                if (secondPartyInfo != null) {
                    name = secondPartyInfo.getName();
                } else {
                    name = null;
                }
            }
            uthLocal3 = transaction.getUthLocal();
            if (uthLocal3 != null) {
                str = "";
            } else {
                str = "";
            }
            uthLocal4 = transaction.getUthLocal();
            if (uthLocal4 != null) {
                strELbhX59K = uthLocal4.mTWLV();
            } else {
                strELbhX59K = null;
            }
            sFMiYaMK94T.rJCQt16(918828794);
            if (strELbhX59K == null) {
                int i3110 = net.one97.paytm.passbook.Gyx10a.a11y_transaction_item;
                if (name == null) {
                    str5 = "";
                } else {
                    str5 = name;
                }
                Object[] objArr15 = {str5, str, strIvfTYNl};
                i35 = 0;
                strELbhX59K = yse280u.JQAVH.eLbhX59K(i3110, objArr15, sFMiYaMK94T, 0);
            } else {
                i35 = 0;
            }
            str2 = strELbhX59K;
            sFMiYaMK94T.uYRSwDm();
            yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_amount_hidden, sFMiYaMK94T, i35);
            sFMiYaMK94T.rJCQt16(918838296);
            if (aNa7XE3 == null) {
                jSMxPLer = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, i35);
            } else {
                jSMxPLer = aNa7XE3.sMxPLer();
            }
            long j1118 = jSMxPLer;
            sFMiYaMK94T.uYRSwDm();
            if (z18) {
                str3 = strIvfTYNl;
                mY3jR2 = mY3jR;
                if (z18) {
                    h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                } else if (z23) {
                    h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
            } else {
                str3 = strIvfTYNl;
                mY3jR2 = mY3jR;
                if (z18) {
                    h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                } else if (z23) {
                    h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, CuakH3s9.eszJ2B0a(), CuakH3s9.eszJ2B0a(), 3, null);
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
            }
            mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            if (z22) {
                obj = null;
                jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
            } else {
                obj = null;
                jqavhQ1ORKN = mY3jR3;
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl15 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, obj).ivfTYNl(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR3.ivfTYNl(jqavhQ1ORKN), h2DWlEszJ2B0a), j1118, null, 2, null));
            String strAXYSYCVY15 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_transaction, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(918884374);
            if ((1879048192 & i14) == 536870912) {
                z25 = true;
            } else {
                z25 = false;
            }
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z25) {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.sVizei(onItemClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.HTDmd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.sVizei(onItemClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY15 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhIvfTYNl15, vVpVRy15, null, false, strAXYSYCVY15, null, (Function0) objSgXstV3, 20, null);
            sFMiYaMK94T.rJCQt16(918886007);
            zMTWLV = sFMiYaMK94T.mTWLV(str2);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.IGWlX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ArqY6z.m7KrVcu(str2, (androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp15 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY15, false, (Function1) objSgXstV4, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd15 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn15 = n1vNRFSd15.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a119 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn15, mY3jR1112.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111117 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp15);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1113 = androidx.compose.ui.node.W7Cnq5.dUI84;
            androidx.compose.ui.JQAVH jqavh18 = jqavh2;
            function0EszJ2B0a = mY3jR1113.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a119, mY3jR1113.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111117, mY3jR1113.dUI84());
            function2AXYSYCVY = mY3jR1113.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111117, mY3jR1113.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt110 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            float f114 = 16;
            androidx.compose.ui.JQAVH jqavhQLLw0g15 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f114), fxz8mb.GU39Hcg.qLLw0g(12));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY15 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd15.ivfTYNl(), mY3jR1112.q1ORKN(), sFMiYaMK94T, 54);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111118 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g15);
            function0EszJ2B0a2 = mY3jR1113.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY15, mY3jR1113.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111118, mY3jR1113.dUI84());
            function2AXYSYCVY2 = mY3jR1113.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111118, mY3jR1113.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU15 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a119 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn());
            uthLocal5 = transaction.getUthLocal();
            if (uthLocal5 != null) {
                aNa7XERjljd6i = null;
            } else {
                aNa7XERjljd6i = null;
            }
            sFMiYaMK94T.rJCQt16(-128106902);
            if (aNa7XERjljd6i == null) {
                r10 = 0;
                jSMxPLer2 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0);
            } else {
                r10 = 0;
                jSMxPLer2 = aNa7XERjljd6i.sMxPLer();
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a1110 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhEszJ2B0a119, jSMxPLer2, r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo-bg");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn15 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1112.ivfTYNl(), r10);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111119 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a1110);
            function0EszJ2B0a3 = mY3jR1113.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn15, mY3jR1113.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp111119, mY3jR1113.dUI84());
            function2AXYSYCVY3 = mY3jR1113.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E111119, mY3jR1113.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS15 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            uthLocal6 = transaction.getUthLocal();
            if (uthLocal6 != null) {
                str4 = null;
            } else {
                str4 = null;
            }
            sFMiYaMK94T.rJCQt16(-1648402336);
            if (str4 == null) {
                unit = null;
            } else {
                androidx.compose.ui.text.ZTkvew3 zTkvew3AXYSYCVY15 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY();
                uthLocal7 = transaction.getUthLocal();
                if (uthLocal7 != null) {
                    aNa7XERjljd6i2 = null;
                } else {
                    aNa7XERjljd6i2 = null;
                }
                sFMiYaMK94T.rJCQt16(-1648397195);
                if (aNa7XERjljd6i2 == null) {
                    jSMxPLer3 = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralInverse, sFMiYaMK94T, 0);
                } else {
                    jSMxPLer3 = aNa7XERjljd6i2.sMxPLer();
                }
                long j1119 = jSMxPLer3;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(mY3jR3, "net.one97.paytm:id/txn-name-initial"), j1119, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3AXYSYCVY15, sFMiYaMK94T, 48, 0, 65528);
                unit = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1648403550);
            if (unit == null) {
                uthLocal8 = transaction.getUthLocal();
                if (uthLocal8 != null) {
                    objQ1ORKN = uthLocal8.q1ORKN();
                } else {
                    objQ1ORKN = null;
                }
                sFMiYaMK94T.rJCQt16(-1648384473);
                if (objQ1ORKN == null) {
                    unit2 = null;
                } else {
                    com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(objQ1ORKN.toString(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), r11p5ikb.GU39Hcg.oZ7qYn()), "net.one97.paytm:id/txn-logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                    unit2 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1648385309);
                if (unit2 == null) {
                    uthLocal9 = transaction.getUthLocal();
                    if (uthLocal9 != null) {
                        numOsx7Pl0E = uthLocal9.osx7Pl0E();
                    } else {
                        numOsx7Pl0E = null;
                    }
                    sFMiYaMK94T.rJCQt16(151179631);
                    if (numOsx7Pl0E != null) {
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(numOsx7Pl0E.intValue(), sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_transaction_icon, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fQLLw0g), "net.one97.paytm:id/txn-default-logo"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
                        Unit unit11115 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit11116 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                Unit unit11117 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhOZ7qYn15 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f114), fxz8mb.GU39Hcg.qLLw0g(i17), 0.0f, 0.0f, 12, null), 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a1110 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd15.oZ7qYn(), mY3jR1112.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1111110 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn15);
            function0EszJ2B0a4 = mY3jR1113.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a1110, mY3jR1113.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp1111110, mY3jR1113.dUI84());
            function2AXYSYCVY4 = mY3jR1113.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            } else {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E1111110, mY3jR1113.osx7Pl0E());
            boolean zAreEqual15 = Intrinsics.areEqual(fjjWA4N.getValue(), Boolean.TRUE);
            sFMiYaMK94T.rJCQt16(-1648332739);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR2.eszJ2B0a()) {
                objSgXstV5 = new Function0() { // from class: net.one97.paytm.passbook.common.compose.Sk4GIh
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.aNB31q(fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            Function2 function19 = function3;
            nyeBEo(transaction, i10, str3, z16, zAreEqual15, vVpVRy15, function19, (Function0) objSgXstV5, sFMiYaMK94T, (i14 & 14) | 12779520 | (i14 & 112) | (i14 & 7168) | ((i34 << 18) & 3670016));
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(-211294754);
            if (z24) {
                androidx.compose.material3.PGzD6265.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-divider"), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 54, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function4 = function19;
            z26 = z24;
            jqavh3 = jqavh18;
            z27 = z21;
            z28 = z22;
            z29 = z23;
            aNa7XE4 = aNa7XE3;
            z30 = z18;
            z31 = z16;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.UhFXwfhx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ArqY6z.fIz14cTt(transaction, i10, z27, z31, z28, z30, z29, z26, aNa7XE4, onItemClick, function4, jqavh3, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit yiLiUsMh(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final void z3luKc(final PaymentHistoryTransactionItems paymentHistoryTransactionItems, final androidx.compose.foundation.interaction.VVpVRy vVpVRy, final Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        CtaMap description;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1009953888);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(paymentHistoryTransactionItems) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(vVpVRy) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1009953888, i11, -1, "net.one97.paytm.passbook.common.compose.TransactionCtaDescription (TransactionItemCompose.kt:354)");
            }
            CtasMap ctasMap = paymentHistoryTransactionItems.getCtasMap();
            final String label = (ctasMap == null || (description = ctasMap.getDescription()) == null) ? null : description.getLabel();
            if (label == null) {
                sFMiYa2 = sFMiYaMK94T;
            } else {
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_open_promotion, sFMiYaMK94T, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3N84TFkA9 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9();
                long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryStrong, sFMiYaMK94T, 0);
                int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null);
                sFMiYaMK94T.rJCQt16(-1335765481);
                boolean zANB31q = ((i11 & 896) == 256) | sFMiYaMK94T.aNB31q(paymentHistoryTransactionItems);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.common.compose.MHwrO
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ArqY6z.egsKh(function1, paymentHistoryTransactionItems);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhUYRSwDm, vVpVRy, null, false, strAXYSYCVY, null, (Function0) objSgXstV, 20, null);
                sFMiYaMK94T.rJCQt16(-1335760481);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(label);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.common.compose.DuA2vx
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ArqY6z.ceTXybVl(label, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(label, S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY, false, (Function1) objSgXstV2, 1, null), "net.one97.paytm:id/txn-cta-map"), jZDWsfFRp, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY, false, 2, 0, null, zTkvew3N84TFkA9, sFMiYa2, 0, 3120, 55288);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.GJpNs6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ArqY6z.d3penA(paymentHistoryTransactionItems, vVpVRy, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit egsKh(Function1 function1, PaymentHistoryTransactionItems paymentHistoryTransactionItems) {
        String str;
        CtaMap description;
        HashMap<String, String> value;
        CtasMap ctasMap = paymentHistoryTransactionItems.getCtasMap();
        if (ctasMap == null || (description = ctasMap.getDescription()) == null || (value = description.getValue()) == null || (str = value.get("deeplink")) == null) {
            str = vCeOCsg.vLnAINe;
        }
        function1.invoke(str);
        return Unit.INSTANCE;
    }
}
