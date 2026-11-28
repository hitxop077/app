package com.paytm.android.pd.tomobile;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p760z3.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $featureJson;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$featureJson = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$featureJson, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            JSONObject jSONObjectOptJSONObject;
            JSONObject jSONObjectOptJSONObject2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$featureJson;
            boolean zOptBoolean = true;
            if (str == null || StringsKt.isBlank(str)) {
                return new com.paytm.android.pd.tomobile.entity.LNd998w(null, Boxing.boxBoolean(true));
            }
            String str2 = this.$featureJson;
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = (jSONObject.isNull("image") || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("image")) == null) ? null : jSONObjectOptJSONObject2.optString("value");
                if (!jSONObject.isNull("isPaytmUser") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("isPaytmUser")) != null) {
                    zOptBoolean = jSONObjectOptJSONObject.optBoolean("value");
                }
                objM429constructorimpl = Result.m429constructorimpl(new com.paytm.android.pd.tomobile.entity.LNd998w(strOptString, Boxing.boxBoolean(zOptBoolean)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                return null;
            }
            return objM429constructorimpl;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.tomobile.entity.LNd998w> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ Function1 eLbhX59K;
        public final /* synthetic */ Function0 eszJ2B0a;

        public MY3jR(Function0 function0, Function0 function1, Function1 function2) {
            this.eszJ2B0a = function0;
            this.aXYSYCVY = function1;
            this.eLbhX59K = function2;
        }

        @Override // com.paytm.utility.permission.JQAVH
        public boolean onBlocked(Context context, ArrayList arrayList) {
            return ((Boolean) this.eLbhX59K.invoke(Boolean.FALSE)).booleanValue();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList arrayList) {
            super.onDenied(context, arrayList);
            this.aXYSYCVY.invoke();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            this.eszJ2B0a.invoke();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onJustBlocked(Context context, ArrayList arrayList, ArrayList arrayList2) {
            this.eLbhX59K.invoke(Boolean.TRUE);
        }
    }

    public static /* synthetic */ void rtsRj(HicDZW hicDZW, Activity activity, Lx1jI.AAnYcst aAnYcst, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aAnYcst = Lx1jI.AAnYcst.Allowed;
        }
        hicDZW.jAM6dcNA(activity, aAnYcst);
    }

    public final boolean aXYSYCVY(String str) {
        return new Regex(".*[a-zA-Z]+.*").matches(str);
    }

    public final String dUI84(String str, String str2) {
        if (str2 == null || StringsKt.isBlank(str2)) {
            return null;
        }
        boolean zSVizei = p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().sVizei();
        boolean zAreEqual = Intrinsics.areEqual(str, "91");
        if ((str == null || zAreEqual) && zSVizei) {
            return "+91 " + str2;
        }
        if (str == null || zAreEqual) {
            return str2;
        }
        return ku.XbU7b.ANY_NON_NULL_MARKER + str + " " + str2;
    }

    public final String eLbhX59K(String pastedText) {
        Intrinsics.checkNotNullParameter(pastedText, "pastedText");
        if (aXYSYCVY(pastedText)) {
            return pastedText;
        }
        String strReplace = new Regex("[^0-9]+").replace(pastedText, "");
        if (strReplace.length() <= 10) {
            return strReplace;
        }
        String strMTWLV = mTWLV(strReplace);
        if (strMTWLV.length() != 12 || !StringsKt.startsWith$default(strMTWLV, "91", false, 2, (Object) null)) {
            return strMTWLV;
        }
        String strSubstring = strMTWLV.substring(2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void eszJ2B0a(Context context, String screenName, Function0 onPermissionGranted, Function0 onPermissionDenied, Function1 onPermissionBlocked) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(onPermissionGranted, "onPermissionGranted");
        Intrinsics.checkNotNullParameter(onPermissionDenied, "onPermissionDenied");
        Intrinsics.checkNotNullParameter(onPermissionBlocked, "onPermissionBlocked");
        VVpVRy.rjljd6i(context, new String[]{"android.permission.READ_CONTACTS"}, VVpVRy.MY3jR.CONTACTS, "PAYTM_DISCOVERY", screenName, screenName, new MY3jR(onPermissionGranted, onPermissionDenied, onPermissionBlocked));
    }

    public final String ivfTYNl(String str) {
        String str2 = new DecimalFormat("##,##,##,##,###." + rjljd6i(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final void jAM6dcNA(Activity context, Lx1jI.AAnYcst flag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flag, "flag");
        Lx1jI.pYrsb(context, flag);
    }

    public final String mTWLV(String str) {
        return new Regex("^0+(?!$)").replaceFirst(str, "");
    }

    public final String oZ7qYn(String str) {
        if (str == null) {
            return "";
        }
        String strGOqrBax = Lx1jI.gOqrBax(str);
        try {
            Intrinsics.checkNotNull(strGOqrBax);
            return StringsKt.contains$default((CharSequence) strGOqrBax, (CharSequence) ".", false, 2, (Object) null) ? ivfTYNl(strGOqrBax) : osx7Pl0E(strGOqrBax);
        } catch (Exception unused) {
            return str;
        }
    }

    public final void oyaOvpOs(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.requestFocus();
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(view, 0);
    }

    public final void q1ORKN(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public final List qLLw0g() {
        return p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().dhljW();
    }

    public final String rJCQt16(String str) {
        if (StringsKt.isBlank(str)) {
            return str;
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex(" ").replace(new Regex("[^\\d+]").replace(str.subSequence(i10, length + 1).toString(), ""), "");
    }

    public final String rjljd6i(String str) {
        int length = (str.length() - 1) - StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
        String str2 = "";
        if (length == 0) {
            return "00";
        }
        for (int i10 = 0; i10 < length && i10 < 2; i10++) {
            str2 = str2 + "0";
        }
        return str2;
    }

    public final boolean uTIfLNK0(CharSequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        if (TextUtils.isEmpty(sequence)) {
            return false;
        }
        int length = sequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isDigit(sequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public final boolean uYRSwDm(String mobile) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        if (!StringsKt.isBlank(mobile)) {
            try {
                if (Integer.parseInt(String.valueOf(mobile.charAt(0))) > 4 && mobile.length() == 10) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    public final boolean yxejkub(String vpa) {
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        if (StringsKt.isBlank(vpa) || vpa.length() > 249) {
            return false;
        }
        if (!new Regex("[0-9]+").matches(vpa) || vpa.length() < 10 || vpa.length() > 12) {
            return StringsKt.contains$default((CharSequence) vpa, (CharSequence) "@", false, 2, (Object) null);
        }
        return false;
    }

    public final String zDWsfFRp(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return "";
        }
        String strRJCQt16 = rJCQt16(str);
        if (strRJCQt16 == null || strRJCQt16.length() <= 10) {
            return strRJCQt16;
        }
        String string = context.getString(VI3TfJlk.pd_mobile_number_prefix_91);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i10 = 2;
        if (StringsKt.startsWith$default(strRJCQt16, string, false, 2, (Object) null)) {
            i10 = 3;
        } else {
            String string2 = context.getString(VI3TfJlk.pd_mobile_number_prefix_91_without_plus);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!StringsKt.startsWith$default(strRJCQt16, string2, false, 2, (Object) null)) {
                String string3 = context.getString(VI3TfJlk.pd_mobile_number_prefix_0);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                i10 = StringsKt.startsWith$default(strRJCQt16, string3, false, 2, (Object) null) ? 1 : 0;
            }
        }
        String strSubstring = strRJCQt16.substring(i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int length = strSubstring.length() - 1;
        int i11 = 0;
        boolean z10 = false;
        while (i11 <= length) {
            boolean z11 = Intrinsics.compare((int) strSubstring.charAt(!z10 ? i11 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i11++;
            } else {
                z10 = true;
            }
        }
        return new Regex(" ").replace(strSubstring.subSequence(i11, length + 1).toString(), "");
    }

    public final Object zPJpxWz(String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(p760z3.RFQ3AA8.eszJ2B0a().wtGiK9b(), new AAnYcst(str, null), continuation);
    }

    public final String osx7Pl0E(String str) {
        String str2 = new DecimalFormat("##,##,##,##,###", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
        Intrinsics.checkNotNullExpressionValue(str2, gVZkz.ETmZfqQWfsFr);
        return str2;
    }
}
