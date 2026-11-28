package com.paytm.android.pd.scanner.usecase;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AXWzg4r implements O5Z56VT6 {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final H3.MY3jR aXYSYCVY;
    public final O3.RFQ3AA8 eLbhX59K;
    public final Jg4Z0Io9 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AXWzg4r.this.eszJ2B0a(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AXWzg4r(Jg4Z0Io9 resolveQRTypeUseCase, H3.MY3jR configStore, O3.RFQ3AA8 communicator) {
        Intrinsics.checkNotNullParameter(resolveQRTypeUseCase, "resolveQRTypeUseCase");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.eszJ2B0a = resolveQRTypeUseCase;
        this.aXYSYCVY = configStore;
        this.eLbhX59K = communicator;
    }

    public final boolean aXYSYCVY(String str, Uri uri) {
        Object objM429constructorimpl;
        boolean zAXYSYCVY = W3.NUIvmoc.aXYSYCVY(this.eLbhX59K.k1RnCK1W(), this.aXYSYCVY.oFBLnx7());
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(uri != null ? uri.getQueryParameterNames() : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        Set set = (Set) objM429constructorimpl;
        boolean z10 = set != null && set.contains("mid") && set != null && set.contains("orderAlreadyCreated");
        boolean zELbhX59K = W3.NUIvmoc.eLbhX59K(uri != null ? uri.getQueryParameter("pa") : null, this.aXYSYCVY.wZvYQ());
        Objects.toString(set);
        return z10 || (zAXYSYCVY && zELbhX59K);
    }

    public final String eLbhX59K(String str) {
        if (str == null) {
            return null;
        }
        if (StringsKt.startsWith$default(str, p497q7.SFMiYa.QR_KEY_IN_UPI_DL, false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str, (CharSequence) SDKConstants.AT_PAYTM, false, 2, (Object) null)) {
            String strSubstring = str.substring(StringsKt.indexOf$default((CharSequence) str, p497q7.SFMiYa.QR_KEY_IN_UPI_DL, 0, false, 6, (Object) null) + 7, StringsKt.indexOf$default((CharSequence) str, "@", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (!StringsKt.startsWith$default(str, "pgqr", false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) str, (CharSequence) SDKConstants.AT_PAYTM, false, 2, (Object) null)) {
            return null;
        }
        String strSubstring2 = str.substring(StringsKt.indexOf$default((CharSequence) str, "pgqr", 0, false, 6, (Object) null) + 4, StringsKt.indexOf$default((CharSequence) str, "@", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.pd.scanner.usecase.O5Z56VT6
    public Object eszJ2B0a(String str, Continuation continuation) {
        AAnYcst aAnYcst;
        String str2;
        AXWzg4r aXWzg4r;
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Object rfq3aa8;
        String str3;
        boolean z10;
        String strReplaceFirst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objEszJ2B0a = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objEszJ2B0a);
            Jg4Z0Io9 jg4Z0Io9 = this.eszJ2B0a;
            aAnYcst.L$0 = this;
            aAnYcst.L$1 = str;
            aAnYcst.label = 1;
            objEszJ2B0a = jg4Z0Io9.eszJ2B0a(str, aAnYcst);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            aXWzg4r = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) aAnYcst.L$1;
            AXWzg4r aXWzg4r2 = (AXWzg4r) aAnYcst.L$0;
            ResultKt.throwOnFailure(objEszJ2B0a);
            str2 = str4;
            aXWzg4r = aXWzg4r2;
        }
        U080F u080f = (U080F) objEszJ2B0a;
        Objects.toString(u080f);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Uri.parse(str2));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        Uri uri = (Uri) objM429constructorimpl;
        if (u080f instanceof U080F.RFQ3AA8.MY3jR) {
            return new SFMiYa.AAnYcst(str2);
        }
        if (u080f instanceof U080F.RFQ3AA8.AAnYcst) {
            try {
                objM429constructorimpl2 = Result.m429constructorimpl(Uri.parse(((U080F.RFQ3AA8.AAnYcst) u080f).eszJ2B0a()));
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                objM429constructorimpl2 = null;
            }
            Uri uri2 = (Uri) objM429constructorimpl2;
            String queryParameter = uri2 != null ? uri2.getQueryParameter("pa") : null;
            U080F.RFQ3AA8.AAnYcst aAnYcst2 = (U080F.RFQ3AA8.AAnYcst) u080f;
            rfq3aa8 = new SFMiYa.RFQ3AA8(aAnYcst2.eszJ2B0a(), queryParameter, aXWzg4r.aXYSYCVY(aAnYcst2.eszJ2B0a(), uri2), str2, W3.NUIvmoc.eLbhX59K(queryParameter, aXWzg4r.aXYSYCVY.qLLw0g()));
        } else {
            if (u080f instanceof U080F.RFQ3AA8.LNd998w) {
                return new SFMiYa.GU39Hcg(str2);
            }
            if (u080f instanceof U080F.RFQ3AA8.XbU7b) {
                return new SFMiYa.Lx1jI(str2);
            }
            if (u080f instanceof U080F.RFQ3AA8.C1097RFQ3AA8) {
                return new SFMiYa.W7Cnq5(str2);
            }
            if (u080f instanceof U080F.RFQ3AA8.W7Cnq5) {
                return new SFMiYa.Bv3FS(str2);
            }
            if (u080f instanceof U080F.RFQ3AA8.GU39Hcg) {
                return new SFMiYa.VVpVRy(str2);
            }
            if (u080f instanceof U080F.RFQ3AA8.HicDZW) {
                return new SFMiYa.C1096SFMiYa(str2);
            }
            if (u080f instanceof U080F.RFQ3AA8.JQAVH) {
                return new SFMiYa.U080F(str2);
            }
            if (u080f instanceof U080F.RFQ3AA8.Lx1jI) {
                return new SFMiYa.VI3TfJlk(str2, false);
            }
            if (!(u080f instanceof U080F.RFQ3AA8.VVpVRy)) {
                if (!(u080f instanceof U080F.RFQ3AA8.Bv3FS)) {
                    if (u080f instanceof U080F.RFQ3AA8.SFMiYa) {
                        List listRtsRj = aXWzg4r.aXYSYCVY.rtsRj();
                        if (!(listRtsRj instanceof Collection) || !listRtsRj.isEmpty()) {
                            Iterator it2 = listRtsRj.iterator();
                            while (it2.hasNext()) {
                                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) it2.next(), false, 2, (Object) null)) {
                                    return new SFMiYa.AXWzg4r(str2);
                                }
                            }
                        }
                        return new SFMiYa.JQAVH(str2);
                    }
                    if (u080f instanceof U080F.RFQ3AA8.N1vNRFSd) {
                        return new SFMiYa.HicDZW(str2);
                    }
                    if (u080f instanceof U080F.RFQ3AA8.C1098U080F) {
                        return new SFMiYa.JmXmcSi(str2);
                    }
                    if (u080f instanceof U080F.MY3jR) {
                        return new SFMiYa.LNd998w(str2);
                    }
                    if (u080f instanceof U080F.AAnYcst) {
                        return new SFMiYa.XbU7b(str2);
                    }
                    if (u080f instanceof U080F.LNd998w) {
                        return new SFMiYa.O5Z56VT6(str2);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                String str5 = str2;
                Iterator it3 = StringsKt.split$default((CharSequence) str5, new String[]{" "}, false, 0, 6, (Object) null).iterator();
                loop0: while (true) {
                    if (it3.hasNext()) {
                        str3 = (String) it3.next();
                        List listRtsRj2 = aXWzg4r.aXYSYCVY.rtsRj();
                        if (!(listRtsRj2 instanceof Collection) || !listRtsRj2.isEmpty()) {
                            Iterator it4 = listRtsRj2.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    if (StringsKt.contains$default((CharSequence) str3, (CharSequence) it4.next(), false, 2, (Object) null)) {
                                    }
                                }
                            }
                        }
                        if (p497q7.Lx1jI.qLLw0g(str3)) {
                            z10 = true;
                            break;
                        }
                    } else {
                        str3 = null;
                    }
                    z10 = false;
                    break;
                }
                if (str3 == null) {
                    return new SFMiYa.N1vNRFSd(str5);
                }
                if (!z10) {
                    return new SFMiYa.Gyx10a(str3, str3, true, str5);
                }
                if (StringsKt.contains$default((CharSequence) str3, (CharSequence) "http://", false, 2, (Object) null)) {
                    strReplaceFirst = new Regex(".*(?=http://)").replaceFirst(str3, "");
                } else if (StringsKt.contains$default((CharSequence) str3, (CharSequence) "https://", false, 2, (Object) null)) {
                    strReplaceFirst = new Regex(".*(?=https://)").replaceFirst(str3, "");
                } else {
                    strReplaceFirst = "http://" + str3;
                }
                return new SFMiYa.Gyx10a(str3, strReplaceFirst, false, str5);
            }
            String queryParameter2 = uri != null ? uri.getQueryParameter(p497q7.SFMiYa.QR_KEY_IN_UPI_DL) : null;
            String queryParameter3 = uri != null ? uri.getQueryParameter("pa") : null;
            boolean zAXYSYCVY = aXWzg4r.aXYSYCVY(str2, uri);
            boolean zELbhX59K = W3.NUIvmoc.eLbhX59K(queryParameter3, aXWzg4r.aXYSYCVY.qLLw0g());
            if (queryParameter2 == null || StringsKt.isBlank(queryParameter2)) {
                String queryParameter4 = uri != null ? uri.getQueryParameter("tr") : null;
                String strELbhX59K = aXWzg4r.eLbhX59K(queryParameter3);
                if (strELbhX59K != null && !StringsKt.isBlank(strELbhX59K)) {
                    rfq3aa8 = new SFMiYa.MY3jR.AAnYcst(str2, strELbhX59K, true, queryParameter3, zELbhX59K);
                } else if (queryParameter4 == null || StringsKt.isBlank(queryParameter4)) {
                    rfq3aa8 = W3.NUIvmoc.eLbhX59K(queryParameter3, aXWzg4r.aXYSYCVY.wZvYQ()) ? new SFMiYa.MY3jR.RFQ3AA8(str2, strELbhX59K, zAXYSYCVY, queryParameter3, zELbhX59K) : new SFMiYa.MY3jR.RFQ3AA8(str2, strELbhX59K, zAXYSYCVY, queryParameter3, zELbhX59K);
                } else {
                    String queryParameter5 = uri.getQueryParameter("nonpaytmqr");
                    if (queryParameter5 == null || StringsKt.isBlank(queryParameter5)) {
                        rfq3aa8 = new SFMiYa.MY3jR.RFQ3AA8(str2, queryParameter5, zAXYSYCVY, queryParameter3, zELbhX59K);
                    } else {
                        if (!aXWzg4r.aXYSYCVY.pv6OM() || !aXWzg4r.aXYSYCVY.pIeOLUO0()) {
                            return new SFMiYa.NUIvmoc(str2, zAXYSYCVY, queryParameter3, zELbhX59K);
                        }
                        rfq3aa8 = new SFMiYa.MY3jR.C1095MY3jR(str2, queryParameter5, true, queryParameter3, zELbhX59K);
                    }
                }
            } else {
                rfq3aa8 = new SFMiYa.MY3jR.AAnYcst(str2, queryParameter2, true, queryParameter3, zELbhX59K);
            }
        }
        return rfq3aa8;
    }
}
