package net.one97.paytm.postpaymentsdk.view.fragments;

import android.content.Context;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.postpaymentsdk.model.InternationalTxnDetails;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSDKUITheme;
import net.one97.paytm.postpaymentsdk.view.custom.CpUzy;
import net.one97.paytm.postpaymentsdk.view.custom.FOuNY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GU39Hcg {
    /* JADX WARN: Code duplicated, block: B:102:0x012c  */
    /* JADX WARN: Code duplicated, block: B:107:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x013e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0140  */
    /* JADX WARN: Code duplicated, block: B:111:0x0143  */
    /* JADX WARN: Code duplicated, block: B:113:0x0146  */
    /* JADX WARN: Code duplicated, block: B:116:0x014a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0151  */
    /* JADX WARN: Code duplicated, block: B:122:0x0166  */
    /* JADX WARN: Code duplicated, block: B:124:0x016a  */
    /* JADX WARN: Code duplicated, block: B:125:0x016f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0172  */
    /* JADX WARN: Code duplicated, block: B:128:0x0177  */
    /* JADX WARN: Code duplicated, block: B:131:0x017e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0186  */
    /* JADX WARN: Code duplicated, block: B:134:0x018b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0190  */
    /* JADX WARN: Code duplicated, block: B:138:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:144:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:147:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:154:0x0219  */
    /* JADX WARN: Code duplicated, block: B:156:0x0221  */
    /* JADX WARN: Code duplicated, block: B:161:0x0231  */
    /* JADX WARN: Code duplicated, block: B:163:0x0234  */
    /* JADX WARN: Code duplicated, block: B:165:0x023c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0241  */
    /* JADX WARN: Code duplicated, block: B:169:0x0246  */
    /* JADX WARN: Code duplicated, block: B:171:0x025b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0269  */
    /* JADX WARN: Code duplicated, block: B:177:0x0284  */
    /* JADX WARN: Code duplicated, block: B:180:0x0293  */
    /* JADX WARN: Code duplicated, block: B:183:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:186:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:190:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x0104  */
    /* JADX WARN: Code duplicated, block: B:88:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x0110  */
    /* JADX WARN: Code duplicated, block: B:93:0x0113  */
    /* JADX WARN: Code duplicated, block: B:95:0x0117  */
    /* JADX WARN: Code duplicated, block: B:97:0x011d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
    public static final void aXYSYCVY(final ArrayList arrayList, String str, final Zk.LNd998w lNd998w, InternationalTxnDetails internationalTxnDetails, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, final net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, final String str2, boolean z10, final PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        String str3;
        Zk.LNd998w lNd998w2;
        int i13;
        int i14;
        InternationalTxnDetails internationalTxnDetails2;
        int i15;
        int i16;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2;
        int i17;
        boolean zANB31q;
        int i18;
        String str4;
        int i19;
        int i20;
        final boolean z11;
        int i21;
        int i22;
        String str5;
        boolean z12;
        InternationalTxnDetails internationalTxnDetails3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        String str6;
        boolean z13;
        net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6;
        String mandateType;
        String mandateSubType;
        TxnMeta txnMeta;
        boolean z14;
        TxnMeta txnMeta2;
        PostPaymentSDKUITheme uiTheme;
        Context context;
        TxnMeta txnMeta3;
        ArrayList metaInfo;
        TxnMeta txnMeta4;
        PostPaymentSDKUITheme uiTheme2;
        final String str7;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final InternationalTxnDetails internationalTxnDetails4;
        net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt7;
        String mandateType2;
        String mandateSubType2;
        TxnMeta txnMeta5;
        PostPaymentSDKUITheme uiTheme3;
        final PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1701536397);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(arrayList) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i23 = i11 & 2;
        if (i23 == 0) {
            str3 = str;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str3) ? 32 : 16;
            }
            if ((4 & i11) != 0) {
                if ((i10 & 384) == 0) {
                    lNd998w2 = lNd998w;
                    if (sFMiYaMK94T.mTWLV(lNd998w2)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i12 |= i13;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                    internationalTxnDetails2 = internationalTxnDetails;
                } else if ((i10 & 3072) == 0) {
                    internationalTxnDetails2 = internationalTxnDetails;
                    if (sFMiYaMK94T.aNB31q(internationalTxnDetails2)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i15;
                } else {
                    internationalTxnDetails2 = internationalTxnDetails;
                }
                i16 = i11 & 16;
                if (i16 != 0) {
                    if ((i10 & 24576) == 0) {
                        postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel;
                        if (sFMiYaMK94T.aNB31q(postPaymentTransactionUIDataModel2)) {
                            i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i17 = 8192;
                        }
                        i12 |= i17;
                    }
                    if ((i11 & 32) != 0) {
                        i12 |= 196608;
                    } else if ((i10 & 196608) == 0) {
                        if ((i10 & 262144) == 0) {
                            zANB31q = sFMiYaMK94T.mTWLV(aAnYcst);
                        } else {
                            zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                        }
                        if (zANB31q) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i12 |= i18;
                    }
                    if ((i11 & 64) != 0) {
                        i12 |= 1572864;
                        str4 = str2;
                    } else {
                        str4 = str2;
                        if ((i10 & 1572864) == 0) {
                            if (sFMiYaMK94T.mTWLV(str4)) {
                                i19 = 1048576;
                            } else {
                                i19 = 524288;
                            }
                            i12 |= i19;
                        }
                    }
                    i20 = 128 & i11;
                    if (i20 != 0) {
                        i12 |= 12582912;
                        z11 = z10;
                    } else {
                        z11 = z10;
                        if ((i10 & 12582912) == 0) {
                            if (sFMiYaMK94T.rtsRj(z11)) {
                                i21 = 8388608;
                            } else {
                                i21 = 4194304;
                            }
                            i12 |= i21;
                        }
                    }
                    if ((256 & i11) != 0) {
                        i12 |= 100663296;
                    } else if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.aNB31q(postPaymentMandateInfoDataModel)) {
                            i22 = 67108864;
                        } else {
                            i22 = 33554432;
                        }
                        i12 |= i22;
                    }
                    if ((38347923 & i12) == 38347922 || !sFMiYaMK94T.aXYSYCVY()) {
                        if (i23 != 0) {
                            str5 = null;
                        } else {
                            str5 = str3;
                        }
                        if (i14 != 0) {
                            internationalTxnDetails2 = null;
                        }
                        if (i16 != 0) {
                            postPaymentTransactionUIDataModel2 = null;
                        }
                        z12 = false;
                        if (i20 != 0) {
                            z11 = false;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                        }
                        if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                            o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType2 = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType2 = null;
                            }
                            if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateType = postPaymentMandateInfoDataModel.getMandateType();
                                } else {
                                    mandateType = null;
                                }
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                                } else {
                                    mandateSubType = null;
                                }
                                if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null && (metaInfo = txnMeta.getMetaInfo()) != null && (!metaInfo.isEmpty())) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null && o5z56vt6.ywA25jds(context, postPaymentTransactionUIDataModel2)) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit2 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                } else {
                                    txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta4 != null) {
                                        uiTheme2 = txnMeta4.getUiTheme();
                                    } else {
                                        uiTheme2 = null;
                                    }
                                    if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                        sFMiYa2.rJCQt16(-1024987964);
                                        int i24 = i12 >> 9;
                                        net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i24 & 896) | (i24 & 7168), 0);
                                        sFMiYa2 = sFMiYa2;
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta == null) {
                                            z14 = false;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        } else {
                                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta2 != null) {
                                                uiTheme = txnMeta2.getUiTheme();
                                            } else {
                                                uiTheme = null;
                                            }
                                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                                sFMiYa2.rJCQt16(-1024668230);
                                                arrayList.size();
                                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                                if (postPaymentTransactionUIDataModel2 != null) {
                                                    z12 = true;
                                                }
                                                if (o5z56vt6.dSqtT(context)) {
                                                    sFMiYa2.rJCQt16(-1024341118);
                                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    sFMiYa2.uYRSwDm();
                                                    Unit unit3 = Unit.INSTANCE;
                                                } else {
                                                    sFMiYa2.rJCQt16(-1024209058);
                                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                    if (txnMeta3 != null) {
                                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                        Unit unit4 = Unit.INSTANCE;
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                }
                                                sFMiYa2.uYRSwDm();
                                            } else {
                                                sFMiYa2.rJCQt16(-1024038186);
                                                sFMiYa2.uYRSwDm();
                                                aAnYcst.oZ7qYn();
                                            }
                                        }
                                    }
                                }
                            } else {
                                txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta5 != null) {
                                    uiTheme3 = txnMeta5.getUiTheme();
                                } else {
                                    uiTheme3 = null;
                                }
                                if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYaMK94T.rJCQt16(-1025327476);
                                    int i25 = i12 >> 3;
                                    net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i25) | (458752 & i25) | (i25 & 3670016), 0);
                                    internationalTxnDetails3 = internationalTxnDetails2;
                                    sFMiYa2 = sFMiYaMK94T;
                                    str6 = str5;
                                    z13 = z11;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    internationalTxnDetails3 = internationalTxnDetails2;
                                    sFMiYa2 = sFMiYaMK94T;
                                    str6 = str5;
                                    z13 = z11;
                                    o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                                    if (postPaymentMandateInfoDataModel != null) {
                                        mandateType = postPaymentMandateInfoDataModel.getMandateType();
                                    } else {
                                        mandateType = null;
                                    }
                                    if (postPaymentMandateInfoDataModel != null) {
                                        mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                                    } else {
                                        mandateSubType = null;
                                    }
                                    if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta == null) {
                                            z14 = false;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        } else {
                                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta2 != null) {
                                                uiTheme = txnMeta2.getUiTheme();
                                            } else {
                                                uiTheme = null;
                                            }
                                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                                sFMiYa2.rJCQt16(-1024668230);
                                                arrayList.size();
                                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                                if (postPaymentTransactionUIDataModel2 != null) {
                                                    z12 = true;
                                                }
                                                if (o5z56vt6.dSqtT(context)) {
                                                    sFMiYa2.rJCQt16(-1024341118);
                                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    sFMiYa2.uYRSwDm();
                                                    Unit unit5 = Unit.INSTANCE;
                                                } else {
                                                    sFMiYa2.rJCQt16(-1024209058);
                                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                    if (txnMeta3 != null) {
                                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                        Unit unit6 = Unit.INSTANCE;
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                }
                                                sFMiYa2.uYRSwDm();
                                            } else {
                                                sFMiYa2.rJCQt16(-1024038186);
                                                sFMiYa2.uYRSwDm();
                                                aAnYcst.oZ7qYn();
                                            }
                                        }
                                    } else {
                                        txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta4 != null) {
                                            uiTheme2 = txnMeta4.getUiTheme();
                                        } else {
                                            uiTheme2 = null;
                                        }
                                        if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                            sFMiYa2.rJCQt16(-1024987964);
                                            int i26 = i12 >> 9;
                                            net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i26 & 896) | (i26 & 7168), 0);
                                            sFMiYa2 = sFMiYa2;
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta == null) {
                                                z14 = false;
                                            } else {
                                                z14 = false;
                                            }
                                            if (z14) {
                                                sFMiYa2.rJCQt16(-1024038186);
                                                sFMiYa2.uYRSwDm();
                                                aAnYcst.oZ7qYn();
                                            } else {
                                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta2 != null) {
                                                    uiTheme = txnMeta2.getUiTheme();
                                                } else {
                                                    uiTheme = null;
                                                }
                                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                                    sFMiYa2.rJCQt16(-1024668230);
                                                    arrayList.size();
                                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                                    if (postPaymentTransactionUIDataModel2 != null) {
                                                        z12 = true;
                                                    }
                                                    if (o5z56vt6.dSqtT(context)) {
                                                        sFMiYa2.rJCQt16(-1024341118);
                                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                        sFMiYa2.uYRSwDm();
                                                        Unit unit7 = Unit.INSTANCE;
                                                    } else {
                                                        sFMiYa2.rJCQt16(-1024209058);
                                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                        if (txnMeta3 != null) {
                                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                            Unit unit8 = Unit.INSTANCE;
                                                        }
                                                        sFMiYa2.uYRSwDm();
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                } else {
                                                    sFMiYa2.rJCQt16(-1024038186);
                                                    sFMiYa2.uYRSwDm();
                                                    aAnYcst.oZ7qYn();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit9 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit10 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i27 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i27 & 896) | (i27 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit11 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit12 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        str7 = str6;
                        sFMiYa3 = sFMiYa2;
                        internationalTxnDetails4 = internationalTxnDetails3;
                        z11 = z13;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        str7 = str3;
                        internationalTxnDetails4 = internationalTxnDetails2;
                        sFMiYa3 = sFMiYaMK94T;
                    }
                    postPaymentTransactionUIDataModel3 = postPaymentTransactionUIDataModel2;
                    oTtpwHNyeBEo = sFMiYa3.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.W7Cnq5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return GU39Hcg.eLbhX59K(arrayList, str7, lNd998w, internationalTxnDetails4, postPaymentTransactionUIDataModel3, aAnYcst, str2, z11, postPaymentMandateInfoDataModel, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel;
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if ((i10 & 262144) == 0) {
                        zANB31q = sFMiYaMK94T.mTWLV(aAnYcst);
                    } else {
                        zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                    }
                    if (zANB31q) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                    str4 = str2;
                } else {
                    str4 = str2;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(str4)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i12 |= i19;
                    }
                }
                i20 = 128 & i11;
                if (i20 != 0) {
                    i12 |= 12582912;
                    z11 = z10;
                } else {
                    z11 = z10;
                    if ((i10 & 12582912) == 0) {
                        if (sFMiYaMK94T.rtsRj(z11)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i12 |= i21;
                    }
                }
                if ((256 & i11) != 0) {
                    i12 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(postPaymentMandateInfoDataModel)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i12 |= i22;
                }
                if ((38347923 & i12) == 38347922) {
                    if (i23 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i14 != 0) {
                        internationalTxnDetails2 = null;
                    }
                    if (i16 != 0) {
                        postPaymentTransactionUIDataModel2 = null;
                    }
                    z12 = false;
                    if (i20 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                    }
                    if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                        o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType2 = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType2 = null;
                        }
                        if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit13 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit14 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i28 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i28 & 896) | (i28 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit15 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit16 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        } else {
                            txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta5 != null) {
                                uiTheme3 = txnMeta5.getUiTheme();
                            } else {
                                uiTheme3 = null;
                            }
                            if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYaMK94T.rJCQt16(-1025327476);
                                int i29 = i12 >> 3;
                                net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i29) | (458752 & i29) | (i29 & 3670016), 0);
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                sFMiYa2.uYRSwDm();
                            } else {
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateType = postPaymentMandateInfoDataModel.getMandateType();
                                } else {
                                    mandateType = null;
                                }
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                                } else {
                                    mandateSubType = null;
                                }
                                if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit17 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit18 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                } else {
                                    txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta4 != null) {
                                        uiTheme2 = txnMeta4.getUiTheme();
                                    } else {
                                        uiTheme2 = null;
                                    }
                                    if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                        sFMiYa2.rJCQt16(-1024987964);
                                        int i210 = i12 >> 9;
                                        net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i210 & 896) | (i210 & 7168), 0);
                                        sFMiYa2 = sFMiYa2;
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta == null) {
                                            z14 = false;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        } else {
                                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta2 != null) {
                                                uiTheme = txnMeta2.getUiTheme();
                                            } else {
                                                uiTheme = null;
                                            }
                                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                                sFMiYa2.rJCQt16(-1024668230);
                                                arrayList.size();
                                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                                if (postPaymentTransactionUIDataModel2 != null) {
                                                    z12 = true;
                                                }
                                                if (o5z56vt6.dSqtT(context)) {
                                                    sFMiYa2.rJCQt16(-1024341118);
                                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    sFMiYa2.uYRSwDm();
                                                    Unit unit19 = Unit.INSTANCE;
                                                } else {
                                                    sFMiYa2.rJCQt16(-1024209058);
                                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                    if (txnMeta3 != null) {
                                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                        Unit unit110 = Unit.INSTANCE;
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                }
                                                sFMiYa2.uYRSwDm();
                                            } else {
                                                sFMiYa2.rJCQt16(-1024038186);
                                                sFMiYa2.uYRSwDm();
                                                aAnYcst.oZ7qYn();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit111 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit112 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i211 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i211 & 896) | (i211 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit113 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit114 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str7 = str6;
                    sFMiYa3 = sFMiYa2;
                    internationalTxnDetails4 = internationalTxnDetails3;
                    z11 = z13;
                } else {
                    if (i23 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i14 != 0) {
                        internationalTxnDetails2 = null;
                    }
                    if (i16 != 0) {
                        postPaymentTransactionUIDataModel2 = null;
                    }
                    z12 = false;
                    if (i20 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                    }
                    if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                        o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType2 = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType2 = null;
                        }
                        if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit115 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit116 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i212 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i212 & 896) | (i212 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit117 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit118 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        } else {
                            txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta5 != null) {
                                uiTheme3 = txnMeta5.getUiTheme();
                            } else {
                                uiTheme3 = null;
                            }
                            if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYaMK94T.rJCQt16(-1025327476);
                                int i213 = i12 >> 3;
                                net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i213) | (458752 & i213) | (i213 & 3670016), 0);
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                sFMiYa2.uYRSwDm();
                            } else {
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateType = postPaymentMandateInfoDataModel.getMandateType();
                                } else {
                                    mandateType = null;
                                }
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                                } else {
                                    mandateSubType = null;
                                }
                                if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit119 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit1110 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                } else {
                                    txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta4 != null) {
                                        uiTheme2 = txnMeta4.getUiTheme();
                                    } else {
                                        uiTheme2 = null;
                                    }
                                    if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                        sFMiYa2.rJCQt16(-1024987964);
                                        int i214 = i12 >> 9;
                                        net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i214 & 896) | (i214 & 7168), 0);
                                        sFMiYa2 = sFMiYa2;
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta == null) {
                                            z14 = false;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        } else {
                                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta2 != null) {
                                                uiTheme = txnMeta2.getUiTheme();
                                            } else {
                                                uiTheme = null;
                                            }
                                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                                sFMiYa2.rJCQt16(-1024668230);
                                                arrayList.size();
                                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                                if (postPaymentTransactionUIDataModel2 != null) {
                                                    z12 = true;
                                                }
                                                if (o5z56vt6.dSqtT(context)) {
                                                    sFMiYa2.rJCQt16(-1024341118);
                                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    sFMiYa2.uYRSwDm();
                                                    Unit unit1111 = Unit.INSTANCE;
                                                } else {
                                                    sFMiYa2.rJCQt16(-1024209058);
                                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                    if (txnMeta3 != null) {
                                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                        Unit unit1112 = Unit.INSTANCE;
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                }
                                                sFMiYa2.uYRSwDm();
                                            } else {
                                                sFMiYa2.rJCQt16(-1024038186);
                                                sFMiYa2.uYRSwDm();
                                                aAnYcst.oZ7qYn();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit1113 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit1114 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i215 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i215 & 896) | (i215 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit1115 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1116 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str7 = str6;
                    sFMiYa3 = sFMiYa2;
                    internationalTxnDetails4 = internationalTxnDetails3;
                    z11 = z13;
                }
                postPaymentTransactionUIDataModel3 = postPaymentTransactionUIDataModel2;
                oTtpwHNyeBEo = sFMiYa3.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return GU39Hcg.eLbhX59K(arrayList, str7, lNd998w, internationalTxnDetails4, postPaymentTransactionUIDataModel3, aAnYcst, str2, z11, postPaymentMandateInfoDataModel, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            lNd998w2 = lNd998w;
            i14 = i11 & 8;
            if (i14 != 0) {
                i12 |= 3072;
                internationalTxnDetails2 = internationalTxnDetails;
            } else if ((i10 & 3072) == 0) {
                internationalTxnDetails2 = internationalTxnDetails;
                if (sFMiYaMK94T.aNB31q(internationalTxnDetails2)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            } else {
                internationalTxnDetails2 = internationalTxnDetails;
            }
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel;
                    if (sFMiYaMK94T.aNB31q(postPaymentTransactionUIDataModel2)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if ((i10 & 262144) == 0) {
                        zANB31q = sFMiYaMK94T.mTWLV(aAnYcst);
                    } else {
                        zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                    }
                    if (zANB31q) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                    str4 = str2;
                } else {
                    str4 = str2;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(str4)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i12 |= i19;
                    }
                }
                i20 = 128 & i11;
                if (i20 != 0) {
                    i12 |= 12582912;
                    z11 = z10;
                } else {
                    z11 = z10;
                    if ((i10 & 12582912) == 0) {
                        if (sFMiYaMK94T.rtsRj(z11)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i12 |= i21;
                    }
                }
                if ((256 & i11) != 0) {
                    i12 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(postPaymentMandateInfoDataModel)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i12 |= i22;
                }
                if ((38347923 & i12) == 38347922) {
                    if (i23 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i14 != 0) {
                        internationalTxnDetails2 = null;
                    }
                    if (i16 != 0) {
                        postPaymentTransactionUIDataModel2 = null;
                    }
                    z12 = false;
                    if (i20 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                    }
                    if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                        o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType2 = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType2 = null;
                        }
                        if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit1117 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1118 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i216 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i216 & 896) | (i216 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit1119 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit11110 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        } else {
                            txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta5 != null) {
                                uiTheme3 = txnMeta5.getUiTheme();
                            } else {
                                uiTheme3 = null;
                            }
                            if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYaMK94T.rJCQt16(-1025327476);
                                int i217 = i12 >> 3;
                                net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i217) | (458752 & i217) | (i217 & 3670016), 0);
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                sFMiYa2.uYRSwDm();
                            } else {
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateType = postPaymentMandateInfoDataModel.getMandateType();
                                } else {
                                    mandateType = null;
                                }
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                                } else {
                                    mandateSubType = null;
                                }
                                if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit11111 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit11112 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                } else {
                                    txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta4 != null) {
                                        uiTheme2 = txnMeta4.getUiTheme();
                                    } else {
                                        uiTheme2 = null;
                                    }
                                    if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                        sFMiYa2.rJCQt16(-1024987964);
                                        int i218 = i12 >> 9;
                                        net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i218 & 896) | (i218 & 7168), 0);
                                        sFMiYa2 = sFMiYa2;
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta == null) {
                                            z14 = false;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        } else {
                                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta2 != null) {
                                                uiTheme = txnMeta2.getUiTheme();
                                            } else {
                                                uiTheme = null;
                                            }
                                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                                sFMiYa2.rJCQt16(-1024668230);
                                                arrayList.size();
                                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                                if (postPaymentTransactionUIDataModel2 != null) {
                                                    z12 = true;
                                                }
                                                if (o5z56vt6.dSqtT(context)) {
                                                    sFMiYa2.rJCQt16(-1024341118);
                                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    sFMiYa2.uYRSwDm();
                                                    Unit unit11113 = Unit.INSTANCE;
                                                } else {
                                                    sFMiYa2.rJCQt16(-1024209058);
                                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                    if (txnMeta3 != null) {
                                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                        Unit unit11114 = Unit.INSTANCE;
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                }
                                                sFMiYa2.uYRSwDm();
                                            } else {
                                                sFMiYa2.rJCQt16(-1024038186);
                                                sFMiYa2.uYRSwDm();
                                                aAnYcst.oZ7qYn();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit11115 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit11116 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i219 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i219 & 896) | (i219 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit11117 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit11118 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str7 = str6;
                    sFMiYa3 = sFMiYa2;
                    internationalTxnDetails4 = internationalTxnDetails3;
                    z11 = z13;
                } else {
                    if (i23 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i14 != 0) {
                        internationalTxnDetails2 = null;
                    }
                    if (i16 != 0) {
                        postPaymentTransactionUIDataModel2 = null;
                    }
                    z12 = false;
                    if (i20 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                    }
                    if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                        o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType2 = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType2 = null;
                        }
                        if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit11119 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit111110 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i2110 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2110 & 896) | (i2110 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit111111 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit111112 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        } else {
                            txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta5 != null) {
                                uiTheme3 = txnMeta5.getUiTheme();
                            } else {
                                uiTheme3 = null;
                            }
                            if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYaMK94T.rJCQt16(-1025327476);
                                int i2111 = i12 >> 3;
                                net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i2111) | (458752 & i2111) | (i2111 & 3670016), 0);
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                sFMiYa2.uYRSwDm();
                            } else {
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateType = postPaymentMandateInfoDataModel.getMandateType();
                                } else {
                                    mandateType = null;
                                }
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                                } else {
                                    mandateSubType = null;
                                }
                                if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit111113 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit111114 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                } else {
                                    txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta4 != null) {
                                        uiTheme2 = txnMeta4.getUiTheme();
                                    } else {
                                        uiTheme2 = null;
                                    }
                                    if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                        sFMiYa2.rJCQt16(-1024987964);
                                        int i2112 = i12 >> 9;
                                        net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2112 & 896) | (i2112 & 7168), 0);
                                        sFMiYa2 = sFMiYa2;
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta == null) {
                                            z14 = false;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        } else {
                                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta2 != null) {
                                                uiTheme = txnMeta2.getUiTheme();
                                            } else {
                                                uiTheme = null;
                                            }
                                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                                sFMiYa2.rJCQt16(-1024668230);
                                                arrayList.size();
                                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                                if (postPaymentTransactionUIDataModel2 != null) {
                                                    z12 = true;
                                                }
                                                if (o5z56vt6.dSqtT(context)) {
                                                    sFMiYa2.rJCQt16(-1024341118);
                                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    sFMiYa2.uYRSwDm();
                                                    Unit unit111115 = Unit.INSTANCE;
                                                } else {
                                                    sFMiYa2.rJCQt16(-1024209058);
                                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                    if (txnMeta3 != null) {
                                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                        Unit unit111116 = Unit.INSTANCE;
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                }
                                                sFMiYa2.uYRSwDm();
                                            } else {
                                                sFMiYa2.rJCQt16(-1024038186);
                                                sFMiYa2.uYRSwDm();
                                                aAnYcst.oZ7qYn();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit111117 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit111118 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i2113 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2113 & 896) | (i2113 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit111119 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1111110 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str7 = str6;
                    sFMiYa3 = sFMiYa2;
                    internationalTxnDetails4 = internationalTxnDetails3;
                    z11 = z13;
                }
                postPaymentTransactionUIDataModel3 = postPaymentTransactionUIDataModel2;
                oTtpwHNyeBEo = sFMiYa3.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return GU39Hcg.eLbhX59K(arrayList, str7, lNd998w, internationalTxnDetails4, postPaymentTransactionUIDataModel3, aAnYcst, str2, z11, postPaymentMandateInfoDataModel, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel;
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if ((i10 & 262144) == 0) {
                    zANB31q = sFMiYaMK94T.mTWLV(aAnYcst);
                } else {
                    zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                }
                if (zANB31q) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i12 |= i18;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
                str4 = str2;
            } else {
                str4 = str2;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str4)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i12 |= i19;
                }
            }
            i20 = 128 & i11;
            if (i20 != 0) {
                i12 |= 12582912;
                z11 = z10;
            } else {
                z11 = z10;
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i12 |= i21;
                }
            }
            if ((256 & i11) != 0) {
                i12 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(postPaymentMandateInfoDataModel)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i12 |= i22;
            }
            if ((38347923 & i12) == 38347922) {
                if (i23 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i14 != 0) {
                    internationalTxnDetails2 = null;
                }
                if (i16 != 0) {
                    postPaymentTransactionUIDataModel2 = null;
                }
                z12 = false;
                if (i20 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                }
                if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                    o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType2 = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType2 = null;
                    }
                    if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit1111111 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit1111112 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i2114 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2114 & 896) | (i2114 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit1111113 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1111114 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    } else {
                        txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta5 != null) {
                            uiTheme3 = txnMeta5.getUiTheme();
                        } else {
                            uiTheme3 = null;
                        }
                        if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYaMK94T.rJCQt16(-1025327476);
                            int i2115 = i12 >> 3;
                            net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i2115) | (458752 & i2115) | (i2115 & 3670016), 0);
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            sFMiYa2.uYRSwDm();
                        } else {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit1111115 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1111116 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i2116 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2116 & 896) | (i2116 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit1111117 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit1111118 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    internationalTxnDetails3 = internationalTxnDetails2;
                    sFMiYa2 = sFMiYaMK94T;
                    str6 = str5;
                    z13 = z11;
                    o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType = null;
                    }
                    if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit1111119 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit11111110 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    } else {
                        txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta4 != null) {
                            uiTheme2 = txnMeta4.getUiTheme();
                        } else {
                            uiTheme2 = null;
                        }
                        if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYa2.rJCQt16(-1024987964);
                            int i2117 = i12 >> 9;
                            net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2117 & 896) | (i2117 & 7168), 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit11111111 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit11111112 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        }
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str7 = str6;
                sFMiYa3 = sFMiYa2;
                internationalTxnDetails4 = internationalTxnDetails3;
                z11 = z13;
            } else {
                if (i23 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i14 != 0) {
                    internationalTxnDetails2 = null;
                }
                if (i16 != 0) {
                    postPaymentTransactionUIDataModel2 = null;
                }
                z12 = false;
                if (i20 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                }
                if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                    o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType2 = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType2 = null;
                    }
                    if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit11111113 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit11111114 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i2118 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2118 & 896) | (i2118 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit11111115 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit11111116 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    } else {
                        txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta5 != null) {
                            uiTheme3 = txnMeta5.getUiTheme();
                        } else {
                            uiTheme3 = null;
                        }
                        if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYaMK94T.rJCQt16(-1025327476);
                            int i2119 = i12 >> 3;
                            net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i2119) | (458752 & i2119) | (i2119 & 3670016), 0);
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            sFMiYa2.uYRSwDm();
                        } else {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit11111117 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit11111118 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i21110 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21110 & 896) | (i21110 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit11111119 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit111111110 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    internationalTxnDetails3 = internationalTxnDetails2;
                    sFMiYa2 = sFMiYaMK94T;
                    str6 = str5;
                    z13 = z11;
                    o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType = null;
                    }
                    if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit111111111 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit111111112 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    } else {
                        txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta4 != null) {
                            uiTheme2 = txnMeta4.getUiTheme();
                        } else {
                            uiTheme2 = null;
                        }
                        if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYa2.rJCQt16(-1024987964);
                            int i21111 = i12 >> 9;
                            net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21111 & 896) | (i21111 & 7168), 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit111111113 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit111111114 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        }
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str7 = str6;
                sFMiYa3 = sFMiYa2;
                internationalTxnDetails4 = internationalTxnDetails3;
                z11 = z13;
            }
            postPaymentTransactionUIDataModel3 = postPaymentTransactionUIDataModel2;
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return GU39Hcg.eLbhX59K(arrayList, str7, lNd998w, internationalTxnDetails4, postPaymentTransactionUIDataModel3, aAnYcst, str2, z11, postPaymentMandateInfoDataModel, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        str3 = str;
        if ((4 & i11) != 0) {
            if ((i10 & 384) == 0) {
                lNd998w2 = lNd998w;
                if (sFMiYaMK94T.mTWLV(lNd998w2)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            i14 = i11 & 8;
            if (i14 != 0) {
                i12 |= 3072;
                internationalTxnDetails2 = internationalTxnDetails;
            } else if ((i10 & 3072) == 0) {
                internationalTxnDetails2 = internationalTxnDetails;
                if (sFMiYaMK94T.aNB31q(internationalTxnDetails2)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            } else {
                internationalTxnDetails2 = internationalTxnDetails;
            }
            i16 = i11 & 16;
            if (i16 != 0) {
                if ((i10 & 24576) == 0) {
                    postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel;
                    if (sFMiYaMK94T.aNB31q(postPaymentTransactionUIDataModel2)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                if ((i11 & 32) != 0) {
                    i12 |= 196608;
                } else if ((i10 & 196608) == 0) {
                    if ((i10 & 262144) == 0) {
                        zANB31q = sFMiYaMK94T.mTWLV(aAnYcst);
                    } else {
                        zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                    }
                    if (zANB31q) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
                if ((i11 & 64) != 0) {
                    i12 |= 1572864;
                    str4 = str2;
                } else {
                    str4 = str2;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.mTWLV(str4)) {
                            i19 = 1048576;
                        } else {
                            i19 = 524288;
                        }
                        i12 |= i19;
                    }
                }
                i20 = 128 & i11;
                if (i20 != 0) {
                    i12 |= 12582912;
                    z11 = z10;
                } else {
                    z11 = z10;
                    if ((i10 & 12582912) == 0) {
                        if (sFMiYaMK94T.rtsRj(z11)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i12 |= i21;
                    }
                }
                if ((256 & i11) != 0) {
                    i12 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(postPaymentMandateInfoDataModel)) {
                        i22 = 67108864;
                    } else {
                        i22 = 33554432;
                    }
                    i12 |= i22;
                }
                if ((38347923 & i12) == 38347922) {
                    if (i23 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i14 != 0) {
                        internationalTxnDetails2 = null;
                    }
                    if (i16 != 0) {
                        postPaymentTransactionUIDataModel2 = null;
                    }
                    z12 = false;
                    if (i20 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                    }
                    if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                        o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType2 = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType2 = null;
                        }
                        if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit111111115 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit111111116 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i21112 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21112 & 896) | (i21112 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit111111117 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit111111118 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        } else {
                            txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta5 != null) {
                                uiTheme3 = txnMeta5.getUiTheme();
                            } else {
                                uiTheme3 = null;
                            }
                            if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYaMK94T.rJCQt16(-1025327476);
                                int i21113 = i12 >> 3;
                                net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i21113) | (458752 & i21113) | (i21113 & 3670016), 0);
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                sFMiYa2.uYRSwDm();
                            } else {
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateType = postPaymentMandateInfoDataModel.getMandateType();
                                } else {
                                    mandateType = null;
                                }
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                                } else {
                                    mandateSubType = null;
                                }
                                if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit111111119 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit1111111110 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                } else {
                                    txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta4 != null) {
                                        uiTheme2 = txnMeta4.getUiTheme();
                                    } else {
                                        uiTheme2 = null;
                                    }
                                    if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                        sFMiYa2.rJCQt16(-1024987964);
                                        int i21114 = i12 >> 9;
                                        net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21114 & 896) | (i21114 & 7168), 0);
                                        sFMiYa2 = sFMiYa2;
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta == null) {
                                            z14 = false;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        } else {
                                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta2 != null) {
                                                uiTheme = txnMeta2.getUiTheme();
                                            } else {
                                                uiTheme = null;
                                            }
                                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                                sFMiYa2.rJCQt16(-1024668230);
                                                arrayList.size();
                                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                                if (postPaymentTransactionUIDataModel2 != null) {
                                                    z12 = true;
                                                }
                                                if (o5z56vt6.dSqtT(context)) {
                                                    sFMiYa2.rJCQt16(-1024341118);
                                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    sFMiYa2.uYRSwDm();
                                                    Unit unit1111111111 = Unit.INSTANCE;
                                                } else {
                                                    sFMiYa2.rJCQt16(-1024209058);
                                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                    if (txnMeta3 != null) {
                                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                        Unit unit1111111112 = Unit.INSTANCE;
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                }
                                                sFMiYa2.uYRSwDm();
                                            } else {
                                                sFMiYa2.rJCQt16(-1024038186);
                                                sFMiYa2.uYRSwDm();
                                                aAnYcst.oZ7qYn();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit1111111113 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit1111111114 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i21115 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21115 & 896) | (i21115 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit1111111115 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1111111116 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str7 = str6;
                    sFMiYa3 = sFMiYa2;
                    internationalTxnDetails4 = internationalTxnDetails3;
                    z11 = z13;
                } else {
                    if (i23 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if (i14 != 0) {
                        internationalTxnDetails2 = null;
                    }
                    if (i16 != 0) {
                        postPaymentTransactionUIDataModel2 = null;
                    }
                    z12 = false;
                    if (i20 != 0) {
                        z11 = false;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                    }
                    if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                        o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType2 = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType2 = null;
                        }
                        if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit1111111117 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1111111118 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i21116 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21116 & 896) | (i21116 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit1111111119 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit11111111110 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        } else {
                            txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta5 != null) {
                                uiTheme3 = txnMeta5.getUiTheme();
                            } else {
                                uiTheme3 = null;
                            }
                            if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYaMK94T.rJCQt16(-1025327476);
                                int i21117 = i12 >> 3;
                                net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i21117) | (458752 & i21117) | (i21117 & 3670016), 0);
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                sFMiYa2.uYRSwDm();
                            } else {
                                internationalTxnDetails3 = internationalTxnDetails2;
                                sFMiYa2 = sFMiYaMK94T;
                                str6 = str5;
                                z13 = z11;
                                o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateType = postPaymentMandateInfoDataModel.getMandateType();
                                } else {
                                    mandateType = null;
                                }
                                if (postPaymentMandateInfoDataModel != null) {
                                    mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                                } else {
                                    mandateSubType = null;
                                }
                                if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit11111111111 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit11111111112 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                } else {
                                    txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta4 != null) {
                                        uiTheme2 = txnMeta4.getUiTheme();
                                    } else {
                                        uiTheme2 = null;
                                    }
                                    if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                        sFMiYa2.rJCQt16(-1024987964);
                                        int i21118 = i12 >> 9;
                                        net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21118 & 896) | (i21118 & 7168), 0);
                                        sFMiYa2 = sFMiYa2;
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta == null) {
                                            z14 = false;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        } else {
                                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta2 != null) {
                                                uiTheme = txnMeta2.getUiTheme();
                                            } else {
                                                uiTheme = null;
                                            }
                                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                                sFMiYa2.rJCQt16(-1024668230);
                                                arrayList.size();
                                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                                if (postPaymentTransactionUIDataModel2 != null) {
                                                    z12 = true;
                                                }
                                                if (o5z56vt6.dSqtT(context)) {
                                                    sFMiYa2.rJCQt16(-1024341118);
                                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    sFMiYa2.uYRSwDm();
                                                    Unit unit11111111113 = Unit.INSTANCE;
                                                } else {
                                                    sFMiYa2.rJCQt16(-1024209058);
                                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                    if (txnMeta3 != null) {
                                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                        Unit unit11111111114 = Unit.INSTANCE;
                                                    }
                                                    sFMiYa2.uYRSwDm();
                                                }
                                                sFMiYa2.uYRSwDm();
                                            } else {
                                                sFMiYa2.rJCQt16(-1024038186);
                                                sFMiYa2.uYRSwDm();
                                                aAnYcst.oZ7qYn();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit11111111115 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit11111111116 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i21119 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21119 & 896) | (i21119 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit11111111117 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit11111111118 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    str7 = str6;
                    sFMiYa3 = sFMiYa2;
                    internationalTxnDetails4 = internationalTxnDetails3;
                    z11 = z13;
                }
                postPaymentTransactionUIDataModel3 = postPaymentTransactionUIDataModel2;
                oTtpwHNyeBEo = sFMiYa3.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return GU39Hcg.eLbhX59K(arrayList, str7, lNd998w, internationalTxnDetails4, postPaymentTransactionUIDataModel3, aAnYcst, str2, z11, postPaymentMandateInfoDataModel, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel;
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if ((i10 & 262144) == 0) {
                    zANB31q = sFMiYaMK94T.mTWLV(aAnYcst);
                } else {
                    zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                }
                if (zANB31q) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i12 |= i18;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
                str4 = str2;
            } else {
                str4 = str2;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str4)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i12 |= i19;
                }
            }
            i20 = 128 & i11;
            if (i20 != 0) {
                i12 |= 12582912;
                z11 = z10;
            } else {
                z11 = z10;
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i12 |= i21;
                }
            }
            if ((256 & i11) != 0) {
                i12 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(postPaymentMandateInfoDataModel)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i12 |= i22;
            }
            if ((38347923 & i12) == 38347922) {
                if (i23 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i14 != 0) {
                    internationalTxnDetails2 = null;
                }
                if (i16 != 0) {
                    postPaymentTransactionUIDataModel2 = null;
                }
                z12 = false;
                if (i20 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                }
                if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                    o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType2 = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType2 = null;
                    }
                    if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit11111111119 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit111111111110 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i211110 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i211110 & 896) | (i211110 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit111111111111 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit111111111112 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    } else {
                        txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta5 != null) {
                            uiTheme3 = txnMeta5.getUiTheme();
                        } else {
                            uiTheme3 = null;
                        }
                        if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYaMK94T.rJCQt16(-1025327476);
                            int i211111 = i12 >> 3;
                            net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i211111) | (458752 & i211111) | (i211111 & 3670016), 0);
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            sFMiYa2.uYRSwDm();
                        } else {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit111111111113 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit111111111114 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i211112 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i211112 & 896) | (i211112 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit111111111115 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit111111111116 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    internationalTxnDetails3 = internationalTxnDetails2;
                    sFMiYa2 = sFMiYaMK94T;
                    str6 = str5;
                    z13 = z11;
                    o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType = null;
                    }
                    if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit111111111117 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit111111111118 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    } else {
                        txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta4 != null) {
                            uiTheme2 = txnMeta4.getUiTheme();
                        } else {
                            uiTheme2 = null;
                        }
                        if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYa2.rJCQt16(-1024987964);
                            int i211113 = i12 >> 9;
                            net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i211113 & 896) | (i211113 & 7168), 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit111111111119 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit1111111111110 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        }
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str7 = str6;
                sFMiYa3 = sFMiYa2;
                internationalTxnDetails4 = internationalTxnDetails3;
                z11 = z13;
            } else {
                if (i23 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i14 != 0) {
                    internationalTxnDetails2 = null;
                }
                if (i16 != 0) {
                    postPaymentTransactionUIDataModel2 = null;
                }
                z12 = false;
                if (i20 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                }
                if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                    o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType2 = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType2 = null;
                    }
                    if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit1111111111111 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit1111111111112 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i211114 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i211114 & 896) | (i211114 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit1111111111113 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1111111111114 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    } else {
                        txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta5 != null) {
                            uiTheme3 = txnMeta5.getUiTheme();
                        } else {
                            uiTheme3 = null;
                        }
                        if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYaMK94T.rJCQt16(-1025327476);
                            int i211115 = i12 >> 3;
                            net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i211115) | (458752 & i211115) | (i211115 & 3670016), 0);
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            sFMiYa2.uYRSwDm();
                        } else {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit1111111111115 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1111111111116 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i211116 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i211116 & 896) | (i211116 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit1111111111117 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit1111111111118 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    internationalTxnDetails3 = internationalTxnDetails2;
                    sFMiYa2 = sFMiYaMK94T;
                    str6 = str5;
                    z13 = z11;
                    o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType = null;
                    }
                    if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit1111111111119 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit11111111111110 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    } else {
                        txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta4 != null) {
                            uiTheme2 = txnMeta4.getUiTheme();
                        } else {
                            uiTheme2 = null;
                        }
                        if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYa2.rJCQt16(-1024987964);
                            int i211117 = i12 >> 9;
                            net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i211117 & 896) | (i211117 & 7168), 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit11111111111111 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit11111111111112 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        }
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str7 = str6;
                sFMiYa3 = sFMiYa2;
                internationalTxnDetails4 = internationalTxnDetails3;
                z11 = z13;
            }
            postPaymentTransactionUIDataModel3 = postPaymentTransactionUIDataModel2;
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return GU39Hcg.eLbhX59K(arrayList, str7, lNd998w, internationalTxnDetails4, postPaymentTransactionUIDataModel3, aAnYcst, str2, z11, postPaymentMandateInfoDataModel, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        lNd998w2 = lNd998w;
        i14 = i11 & 8;
        if (i14 != 0) {
            i12 |= 3072;
            internationalTxnDetails2 = internationalTxnDetails;
        } else if ((i10 & 3072) == 0) {
            internationalTxnDetails2 = internationalTxnDetails;
            if (sFMiYaMK94T.aNB31q(internationalTxnDetails2)) {
                i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i15 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i15;
        } else {
            internationalTxnDetails2 = internationalTxnDetails;
        }
        i16 = i11 & 16;
        if (i16 != 0) {
            if ((i10 & 24576) == 0) {
                postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel;
                if (sFMiYaMK94T.aNB31q(postPaymentTransactionUIDataModel2)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i12 |= i17;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if ((i10 & 262144) == 0) {
                    zANB31q = sFMiYaMK94T.mTWLV(aAnYcst);
                } else {
                    zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                }
                if (zANB31q) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i12 |= i18;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
                str4 = str2;
            } else {
                str4 = str2;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(str4)) {
                        i19 = 1048576;
                    } else {
                        i19 = 524288;
                    }
                    i12 |= i19;
                }
            }
            i20 = 128 & i11;
            if (i20 != 0) {
                i12 |= 12582912;
                z11 = z10;
            } else {
                z11 = z10;
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i12 |= i21;
                }
            }
            if ((256 & i11) != 0) {
                i12 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(postPaymentMandateInfoDataModel)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i12 |= i22;
            }
            if ((38347923 & i12) == 38347922) {
                if (i23 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i14 != 0) {
                    internationalTxnDetails2 = null;
                }
                if (i16 != 0) {
                    postPaymentTransactionUIDataModel2 = null;
                }
                z12 = false;
                if (i20 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                }
                if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                    o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType2 = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType2 = null;
                    }
                    if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit11111111111113 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit11111111111114 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i211118 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i211118 & 896) | (i211118 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit11111111111115 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit11111111111116 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    } else {
                        txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta5 != null) {
                            uiTheme3 = txnMeta5.getUiTheme();
                        } else {
                            uiTheme3 = null;
                        }
                        if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYaMK94T.rJCQt16(-1025327476);
                            int i211119 = i12 >> 3;
                            net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i211119) | (458752 & i211119) | (i211119 & 3670016), 0);
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            sFMiYa2.uYRSwDm();
                        } else {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit11111111111117 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit11111111111118 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i2111110 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2111110 & 896) | (i2111110 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit11111111111119 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit111111111111110 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    internationalTxnDetails3 = internationalTxnDetails2;
                    sFMiYa2 = sFMiYaMK94T;
                    str6 = str5;
                    z13 = z11;
                    o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType = null;
                    }
                    if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit111111111111111 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit111111111111112 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    } else {
                        txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta4 != null) {
                            uiTheme2 = txnMeta4.getUiTheme();
                        } else {
                            uiTheme2 = null;
                        }
                        if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYa2.rJCQt16(-1024987964);
                            int i2111111 = i12 >> 9;
                            net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2111111 & 896) | (i2111111 & 7168), 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit111111111111113 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit111111111111114 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        }
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str7 = str6;
                sFMiYa3 = sFMiYa2;
                internationalTxnDetails4 = internationalTxnDetails3;
                z11 = z13;
            } else {
                if (i23 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if (i14 != 0) {
                    internationalTxnDetails2 = null;
                }
                if (i16 != 0) {
                    postPaymentTransactionUIDataModel2 = null;
                }
                z12 = false;
                if (i20 != 0) {
                    z11 = false;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
                }
                if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                    o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType2 = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType2 = null;
                    }
                    if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit111111111111115 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit111111111111116 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i2111112 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2111112 & 896) | (i2111112 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit111111111111117 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit111111111111118 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    } else {
                        txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta5 != null) {
                            uiTheme3 = txnMeta5.getUiTheme();
                        } else {
                            uiTheme3 = null;
                        }
                        if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYaMK94T.rJCQt16(-1025327476);
                            int i2111113 = i12 >> 3;
                            net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i2111113) | (458752 & i2111113) | (i2111113 & 3670016), 0);
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            sFMiYa2.uYRSwDm();
                        } else {
                            internationalTxnDetails3 = internationalTxnDetails2;
                            sFMiYa2 = sFMiYaMK94T;
                            str6 = str5;
                            z13 = z11;
                            o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateType = postPaymentMandateInfoDataModel.getMandateType();
                            } else {
                                mandateType = null;
                            }
                            if (postPaymentMandateInfoDataModel != null) {
                                mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                            } else {
                                mandateSubType = null;
                            }
                            if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit111111111111119 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit1111111111111110 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            } else {
                                txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta4 != null) {
                                    uiTheme2 = txnMeta4.getUiTheme();
                                } else {
                                    uiTheme2 = null;
                                }
                                if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                    sFMiYa2.rJCQt16(-1024987964);
                                    int i2111114 = i12 >> 9;
                                    net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2111114 & 896) | (i2111114 & 7168), 0);
                                    sFMiYa2 = sFMiYa2;
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta == null) {
                                        z14 = false;
                                    } else {
                                        z14 = false;
                                    }
                                    if (z14) {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    } else {
                                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta2 != null) {
                                            uiTheme = txnMeta2.getUiTheme();
                                        } else {
                                            uiTheme = null;
                                        }
                                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                            sFMiYa2.rJCQt16(-1024668230);
                                            arrayList.size();
                                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                            if (postPaymentTransactionUIDataModel2 != null) {
                                                z12 = true;
                                            }
                                            if (o5z56vt6.dSqtT(context)) {
                                                sFMiYa2.rJCQt16(-1024341118);
                                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                sFMiYa2.uYRSwDm();
                                                Unit unit1111111111111111 = Unit.INSTANCE;
                                            } else {
                                                sFMiYa2.rJCQt16(-1024209058);
                                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                                if (txnMeta3 != null) {
                                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                    Unit unit1111111111111112 = Unit.INSTANCE;
                                                }
                                                sFMiYa2.uYRSwDm();
                                            }
                                            sFMiYa2.uYRSwDm();
                                        } else {
                                            sFMiYa2.rJCQt16(-1024038186);
                                            sFMiYa2.uYRSwDm();
                                            aAnYcst.oZ7qYn();
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    internationalTxnDetails3 = internationalTxnDetails2;
                    sFMiYa2 = sFMiYaMK94T;
                    str6 = str5;
                    z13 = z11;
                    o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType = null;
                    }
                    if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit1111111111111113 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit1111111111111114 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    } else {
                        txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta4 != null) {
                            uiTheme2 = txnMeta4.getUiTheme();
                        } else {
                            uiTheme2 = null;
                        }
                        if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYa2.rJCQt16(-1024987964);
                            int i2111115 = i12 >> 9;
                            net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2111115 & 896) | (i2111115 & 7168), 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit1111111111111115 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit1111111111111116 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        }
                    }
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str7 = str6;
                sFMiYa3 = sFMiYa2;
                internationalTxnDetails4 = internationalTxnDetails3;
                z11 = z13;
            }
            postPaymentTransactionUIDataModel3 = postPaymentTransactionUIDataModel2;
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return GU39Hcg.eLbhX59K(arrayList, str7, lNd998w, internationalTxnDetails4, postPaymentTransactionUIDataModel3, aAnYcst, str2, z11, postPaymentMandateInfoDataModel, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        postPaymentTransactionUIDataModel2 = postPaymentTransactionUIDataModel;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if ((i10 & 262144) == 0) {
                zANB31q = sFMiYaMK94T.mTWLV(aAnYcst);
            } else {
                zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
            }
            if (zANB31q) {
                i18 = 131072;
            } else {
                i18 = 65536;
            }
            i12 |= i18;
        }
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
            str4 = str2;
        } else {
            str4 = str2;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(str4)) {
                    i19 = 1048576;
                } else {
                    i19 = 524288;
                }
                i12 |= i19;
            }
        }
        i20 = 128 & i11;
        if (i20 != 0) {
            i12 |= 12582912;
            z11 = z10;
        } else {
            z11 = z10;
            if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i12 |= i21;
            }
        }
        if ((256 & i11) != 0) {
            i12 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            if (sFMiYaMK94T.aNB31q(postPaymentMandateInfoDataModel)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i12 |= i22;
        }
        if ((38347923 & i12) == 38347922) {
            if (i23 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i14 != 0) {
                internationalTxnDetails2 = null;
            }
            if (i16 != 0) {
                postPaymentTransactionUIDataModel2 = null;
            }
            z12 = false;
            if (i20 != 0) {
                z11 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
            }
            if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                if (postPaymentMandateInfoDataModel != null) {
                    mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                } else {
                    mandateType2 = null;
                }
                if (postPaymentMandateInfoDataModel != null) {
                    mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                } else {
                    mandateSubType2 = null;
                }
                if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                    internationalTxnDetails3 = internationalTxnDetails2;
                    sFMiYa2 = sFMiYaMK94T;
                    str6 = str5;
                    z13 = z11;
                    o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType = null;
                    }
                    if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit1111111111111117 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit1111111111111118 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    } else {
                        txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta4 != null) {
                            uiTheme2 = txnMeta4.getUiTheme();
                        } else {
                            uiTheme2 = null;
                        }
                        if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYa2.rJCQt16(-1024987964);
                            int i2111116 = i12 >> 9;
                            net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2111116 & 896) | (i2111116 & 7168), 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit1111111111111119 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit11111111111111110 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        }
                    }
                } else {
                    txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                    if (txnMeta5 != null) {
                        uiTheme3 = txnMeta5.getUiTheme();
                    } else {
                        uiTheme3 = null;
                    }
                    if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                        sFMiYaMK94T.rJCQt16(-1025327476);
                        int i2111117 = i12 >> 3;
                        net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i2111117) | (458752 & i2111117) | (i2111117 & 3670016), 0);
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        sFMiYa2.uYRSwDm();
                    } else {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit11111111111111111 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit11111111111111112 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i2111118 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2111118 & 896) | (i2111118 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit11111111111111113 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit11111111111111114 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                internationalTxnDetails3 = internationalTxnDetails2;
                sFMiYa2 = sFMiYaMK94T;
                str6 = str5;
                z13 = z11;
                o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                if (postPaymentMandateInfoDataModel != null) {
                    mandateType = postPaymentMandateInfoDataModel.getMandateType();
                } else {
                    mandateType = null;
                }
                if (postPaymentMandateInfoDataModel != null) {
                    mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                } else {
                    mandateSubType = null;
                }
                if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                    if (txnMeta == null) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        sFMiYa2.rJCQt16(-1024038186);
                        sFMiYa2.uYRSwDm();
                        aAnYcst.oZ7qYn();
                    } else {
                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta2 != null) {
                            uiTheme = txnMeta2.getUiTheme();
                        } else {
                            uiTheme = null;
                        }
                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                            sFMiYa2.rJCQt16(-1024668230);
                            arrayList.size();
                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                            if (postPaymentTransactionUIDataModel2 != null) {
                                z12 = true;
                            }
                            if (o5z56vt6.dSqtT(context)) {
                                sFMiYa2.rJCQt16(-1024341118);
                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                sFMiYa2.uYRSwDm();
                                Unit unit11111111111111115 = Unit.INSTANCE;
                            } else {
                                sFMiYa2.rJCQt16(-1024209058);
                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta3 != null) {
                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    Unit unit11111111111111116 = Unit.INSTANCE;
                                }
                                sFMiYa2.uYRSwDm();
                            }
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        }
                    }
                } else {
                    txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                    if (txnMeta4 != null) {
                        uiTheme2 = txnMeta4.getUiTheme();
                    } else {
                        uiTheme2 = null;
                    }
                    if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                        sFMiYa2.rJCQt16(-1024987964);
                        int i2111119 = i12 >> 9;
                        net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i2111119 & 896) | (i2111119 & 7168), 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit11111111111111117 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit11111111111111118 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    }
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str7 = str6;
            sFMiYa3 = sFMiYa2;
            internationalTxnDetails4 = internationalTxnDetails3;
            z11 = z13;
        } else {
            if (i23 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i14 != 0) {
                internationalTxnDetails2 = null;
            }
            if (i16 != 0) {
                postPaymentTransactionUIDataModel2 = null;
            }
            z12 = false;
            if (i20 != 0) {
                z11 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1701536397, i12, -1, "net.one97.paytm.postpaymentsdk.view.fragments.BottomSheetCompose (MinimalisticBSDialogFragment.kt:385)");
            }
            if (ivfTYNl((TxnMeta) CollectionsKt.firstOrNull((List) arrayList), internationalTxnDetails2)) {
                o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                if (postPaymentMandateInfoDataModel != null) {
                    mandateType2 = postPaymentMandateInfoDataModel.getMandateType();
                } else {
                    mandateType2 = null;
                }
                if (postPaymentMandateInfoDataModel != null) {
                    mandateSubType2 = postPaymentMandateInfoDataModel.getMandateSubType();
                } else {
                    mandateSubType2 = null;
                }
                if (o5z56vt7.eS7gMnr(mandateType2, mandateSubType2)) {
                    internationalTxnDetails3 = internationalTxnDetails2;
                    sFMiYa2 = sFMiYaMK94T;
                    str6 = str5;
                    z13 = z11;
                    o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateType = postPaymentMandateInfoDataModel.getMandateType();
                    } else {
                        mandateType = null;
                    }
                    if (postPaymentMandateInfoDataModel != null) {
                        mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                    } else {
                        mandateSubType = null;
                    }
                    if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit11111111111111119 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit111111111111111110 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    } else {
                        txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta4 != null) {
                            uiTheme2 = txnMeta4.getUiTheme();
                        } else {
                            uiTheme2 = null;
                        }
                        if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                            sFMiYa2.rJCQt16(-1024987964);
                            int i21111110 = i12 >> 9;
                            net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21111110 & 896) | (i21111110 & 7168), 0);
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit111111111111111111 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit111111111111111112 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        }
                    }
                } else {
                    txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                    if (txnMeta5 != null) {
                        uiTheme3 = txnMeta5.getUiTheme();
                    } else {
                        uiTheme3 = null;
                    }
                    if (uiTheme3 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                        sFMiYaMK94T.rJCQt16(-1025327476);
                        int i21111111 = i12 >> 3;
                        net.one97.paytm.postpaymentsdk.view.custom.ZTkvew3.sMxPLer((TxnMeta) CollectionsKt.first((List) arrayList), str5, lNd998w2, internationalTxnDetails2, aAnYcst, str4, z11, sFMiYaMK94T, (i12 & 8176) | (57344 & i21111111) | (458752 & i21111111) | (i21111111 & 3670016), 0);
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        sFMiYa2.uYRSwDm();
                    } else {
                        internationalTxnDetails3 = internationalTxnDetails2;
                        sFMiYa2 = sFMiYaMK94T;
                        str6 = str5;
                        z13 = z11;
                        o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateType = postPaymentMandateInfoDataModel.getMandateType();
                        } else {
                            mandateType = null;
                        }
                        if (postPaymentMandateInfoDataModel != null) {
                            mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                        } else {
                            mandateSubType = null;
                        }
                        if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                            txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta == null) {
                                z14 = false;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            } else {
                                txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta2 != null) {
                                    uiTheme = txnMeta2.getUiTheme();
                                } else {
                                    uiTheme = null;
                                }
                                if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                    sFMiYa2.rJCQt16(-1024668230);
                                    arrayList.size();
                                    context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                    if (postPaymentTransactionUIDataModel2 != null) {
                                        z12 = true;
                                    }
                                    if (o5z56vt6.dSqtT(context)) {
                                        sFMiYa2.rJCQt16(-1024341118);
                                        FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        sFMiYa2.uYRSwDm();
                                        Unit unit111111111111111113 = Unit.INSTANCE;
                                    } else {
                                        sFMiYa2.rJCQt16(-1024209058);
                                        txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                        if (txnMeta3 != null) {
                                            CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            Unit unit111111111111111114 = Unit.INSTANCE;
                                        }
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                }
                            }
                        } else {
                            txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta4 != null) {
                                uiTheme2 = txnMeta4.getUiTheme();
                            } else {
                                uiTheme2 = null;
                            }
                            if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                                sFMiYa2.rJCQt16(-1024987964);
                                int i21111112 = i12 >> 9;
                                net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21111112 & 896) | (i21111112 & 7168), 0);
                                sFMiYa2 = sFMiYa2;
                                sFMiYa2.uYRSwDm();
                            } else {
                                txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta == null) {
                                    z14 = false;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sFMiYa2.rJCQt16(-1024038186);
                                    sFMiYa2.uYRSwDm();
                                    aAnYcst.oZ7qYn();
                                } else {
                                    txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta2 != null) {
                                        uiTheme = txnMeta2.getUiTheme();
                                    } else {
                                        uiTheme = null;
                                    }
                                    if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                        sFMiYa2.rJCQt16(-1024668230);
                                        arrayList.size();
                                        context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                        if (postPaymentTransactionUIDataModel2 != null) {
                                            z12 = true;
                                        }
                                        if (o5z56vt6.dSqtT(context)) {
                                            sFMiYa2.rJCQt16(-1024341118);
                                            FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                            sFMiYa2.uYRSwDm();
                                            Unit unit111111111111111115 = Unit.INSTANCE;
                                        } else {
                                            sFMiYa2.rJCQt16(-1024209058);
                                            txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                            if (txnMeta3 != null) {
                                                CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                                Unit unit111111111111111116 = Unit.INSTANCE;
                                            }
                                            sFMiYa2.uYRSwDm();
                                        }
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        sFMiYa2.rJCQt16(-1024038186);
                                        sFMiYa2.uYRSwDm();
                                        aAnYcst.oZ7qYn();
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                internationalTxnDetails3 = internationalTxnDetails2;
                sFMiYa2 = sFMiYaMK94T;
                str6 = str5;
                z13 = z11;
                o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
                if (postPaymentMandateInfoDataModel != null) {
                    mandateType = postPaymentMandateInfoDataModel.getMandateType();
                } else {
                    mandateType = null;
                }
                if (postPaymentMandateInfoDataModel != null) {
                    mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
                } else {
                    mandateSubType = null;
                }
                if (!o5z56vt6.eS7gMnr(mandateType, mandateSubType)) {
                    txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                    if (txnMeta == null) {
                        z14 = false;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        sFMiYa2.rJCQt16(-1024038186);
                        sFMiYa2.uYRSwDm();
                        aAnYcst.oZ7qYn();
                    } else {
                        txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta2 != null) {
                            uiTheme = txnMeta2.getUiTheme();
                        } else {
                            uiTheme = null;
                        }
                        if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                            sFMiYa2.rJCQt16(-1024668230);
                            arrayList.size();
                            context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                            if (postPaymentTransactionUIDataModel2 != null) {
                                z12 = true;
                            }
                            if (o5z56vt6.dSqtT(context)) {
                                sFMiYa2.rJCQt16(-1024341118);
                                FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                sFMiYa2.uYRSwDm();
                                Unit unit111111111111111117 = Unit.INSTANCE;
                            } else {
                                sFMiYa2.rJCQt16(-1024209058);
                                txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                if (txnMeta3 != null) {
                                    CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    Unit unit111111111111111118 = Unit.INSTANCE;
                                }
                                sFMiYa2.uYRSwDm();
                            }
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        }
                    }
                } else {
                    txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                    if (txnMeta4 != null) {
                        uiTheme2 = txnMeta4.getUiTheme();
                    } else {
                        uiTheme2 = null;
                    }
                    if (uiTheme2 == PostPaymentSDKUITheme.UNIFIEDSHEET) {
                        sFMiYa2.rJCQt16(-1024987964);
                        int i21111113 = i12 >> 9;
                        net.one97.paytm.postpaymentsdk.view.custom.TPlO3.dUI84((TxnMeta) CollectionsKt.first((List) arrayList), postPaymentMandateInfoDataModel, aAnYcst, str2, sFMiYa2, ((i12 >> 21) & 112) | (i21111113 & 896) | (i21111113 & 7168), 0);
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                        if (txnMeta == null) {
                            z14 = false;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            sFMiYa2.rJCQt16(-1024038186);
                            sFMiYa2.uYRSwDm();
                            aAnYcst.oZ7qYn();
                        } else {
                            txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                            if (txnMeta2 != null) {
                                uiTheme = txnMeta2.getUiTheme();
                            } else {
                                uiTheme = null;
                            }
                            if (uiTheme == PostPaymentSDKUITheme.MINIMILISTIC) {
                                sFMiYa2.rJCQt16(-1024668230);
                                arrayList.size();
                                context = (Context) sFMiYa2.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                                if (postPaymentTransactionUIDataModel2 != null) {
                                    z12 = true;
                                }
                                if (o5z56vt6.dSqtT(context)) {
                                    sFMiYa2.rJCQt16(-1024341118);
                                    FOuNY.jAM6dcNA(CollectionsKt.take(arrayList, 2), aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                    sFMiYa2.uYRSwDm();
                                    Unit unit111111111111111119 = Unit.INSTANCE;
                                } else {
                                    sFMiYa2.rJCQt16(-1024209058);
                                    txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) arrayList);
                                    if (txnMeta3 != null) {
                                        CpUzy.jAM6dcNA(txnMeta3, aAnYcst, z12, sFMiYa2, (i12 >> 12) & 112, 0);
                                        Unit unit1111111111111111110 = Unit.INSTANCE;
                                    }
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1024038186);
                                sFMiYa2.uYRSwDm();
                                aAnYcst.oZ7qYn();
                            }
                        }
                    }
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str7 = str6;
            sFMiYa3 = sFMiYa2;
            internationalTxnDetails4 = internationalTxnDetails3;
            z11 = z13;
        }
        postPaymentTransactionUIDataModel3 = postPaymentTransactionUIDataModel2;
        oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.eLbhX59K(arrayList, str7, lNd998w, internationalTxnDetails4, postPaymentTransactionUIDataModel3, aAnYcst, str2, z11, postPaymentMandateInfoDataModel, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(ArrayList arrayList, String str, Zk.LNd998w lNd998w, InternationalTxnDetails internationalTxnDetails, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, net.one97.paytm.postpaymentsdk.util.AAnYcst aAnYcst, String str2, boolean z10, PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(arrayList, str, lNd998w, internationalTxnDetails, postPaymentTransactionUIDataModel, aAnYcst, str2, z10, postPaymentMandateInfoDataModel, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final boolean ivfTYNl(TxnMeta txnMeta, InternationalTxnDetails internationalTxnDetails) {
        String header;
        String umnNo;
        String referenceSecondDescription;
        if (internationalTxnDetails != null) {
            return true;
        }
        if (txnMeta == null) {
            return false;
        }
        TxnReferenceInfo txnReferenceInfo = txnMeta.getTxnReferenceInfo();
        ArrayList timeLine = txnMeta.getTimeLine();
        return ((timeLine == null || timeLine.isEmpty()) && txnMeta.getConvenienceFeeDetails() == null && ((header = txnMeta.getHeader()) == null || StringsKt.isBlank(header)) && (txnReferenceInfo == null || (StringsKt.isBlank(txnReferenceInfo.getReferenceNo()) && StringsKt.isBlank(txnReferenceInfo.getReferenceDescription()) && (((umnNo = txnReferenceInfo.getUmnNo()) == null || StringsKt.isBlank(umnNo)) && ((referenceSecondDescription = txnReferenceInfo.getReferenceSecondDescription()) == null || referenceSecondDescription.length() == 0))))) ? false : true;
    }
}
