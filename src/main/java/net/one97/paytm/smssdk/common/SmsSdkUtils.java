package net.one97.paytm.smssdk.common;

import android.R;
import android.animation.Animator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.RFQ3AA8;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.utility.permission.VVpVRy;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.XbU7b;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p056bn.LNd998w;
import p482pn.SmsReceiverData;
import p497q7.FtRxP0tp;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SmsSdkUtils {
    public static boolean ivfTYNl;
    public static final Companion eszJ2B0a = new Companion(null);
    public static final String aXYSYCVY = "SmsSdkUtils";
    public static final Gson eLbhX59K = new Gson();
    public static String zDWsfFRp = "net.one97.paytm";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class AAnYcst implements LNd998w {
            public final /* synthetic */ SFMiYa eszJ2B0a;

            public AAnYcst(SFMiYa sFMiYa) {
                this.eszJ2B0a = sFMiYa;
            }

            @Override // p056bn.LNd998w
            public void eszJ2B0a() {
                SFMiYa sFMiYa = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(Boolean.FALSE));
            }

            @Override // p056bn.LNd998w
            public void onSuccess() {
                SFMiYa sFMiYa = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(Boolean.TRUE));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class MY3jR implements Animator.AnimatorListener {
            public final /* synthetic */ RFQ3AA8 eszJ2B0a;

            public MY3jR(RFQ3AA8 rfq3aa8) {
                this.eszJ2B0a = rfq3aa8;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.eszJ2B0a.dismissAllowingStateLoss();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void dUI84(DialogInterface dialogInterface) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(net.one97.paytm.smssdk.LNd998w.design_bottom_sheet);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((FrameLayout) viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            bottomSheetBehaviorFrom.setState(3);
        }

        public static final void ivfTYNl(Context context, DialogInterface dialogInterface, int i10) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            Uri uriFromParts = Uri.fromParts(p497q7.SFMiYa.KEY_PACKAGE, context != null ? context.getPackageName() : null, null);
            Intrinsics.checkNotNullExpressionValue(uriFromParts, "fromParts(...)");
            intent.setData(uriFromParts);
            context.startActivity(intent);
        }

        public final void aNB31q(Context context, long j10) throws JSONException {
            Intrinsics.checkNotNullParameter(context, "context");
            net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(context).wtGiK9b("key_resource_last_sync_time_map", ceTXybVl(context, j10).toString(), false);
        }

        public final SmsReceiverData bsO5Vo(int i10, SubscriptionInfo subscriptionInfo, String str, int i11) {
            if (str != null && !StringsKt.isBlank(str) && i10 == i11) {
                SmsReceiverData smsReceiverData = new SmsReceiverData(str, subscriptionInfo.getCarrierName().toString());
                smsReceiverData.getReceiverNumber();
                smsReceiverData.getReceiverOperator();
                return smsReceiverData;
            }
            if (subscriptionInfo.getSubscriptionId() != i10) {
                return null;
            }
            SmsReceiverData smsReceiverData2 = new SmsReceiverData(subscriptionInfo.getNumber(), subscriptionInfo.getCarrierName().toString());
            smsReceiverData2.getReceiverNumber();
            smsReceiverData2.getReceiverOperator();
            return smsReceiverData2;
        }

        public final String c1pvtY() {
            return SmsSdkUtils.aXYSYCVY;
        }

        public final JSONObject ceTXybVl(Context context, long j10) throws JSONException {
            JSONObject jSONObjectEImdmIyv = eImdmIyv(context);
            jSONObjectEImdmIyv.put(mTWLV(context), j10);
            return jSONObjectEImdmIyv;
        }

        public final void d3penA(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            SmsSdkUtils.zDWsfFRp = str;
        }

        public final JSONObject eImdmIyv(Context context) {
            return new JSONObject(net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(context).bsO5Vo("key_resource_last_sync_time_map", new JSONObject().toString(), false));
        }

        public final boolean eLbhX59K(Context context, String permission) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(permission, "permission");
            return fc6oya3h.RFQ3AA8.eszJ2B0a(context, permission) == 0;
        }

        public final void eTQUrp(TextView textView, TextView textView2) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            textView.setVisibility(8);
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }

        public final HashMap egsKh(String strConfig) {
            Intrinsics.checkNotNullParameter(strConfig, "strConfig");
            try {
                HashMap map = (HashMap) yxejkub().fromJson(strConfig, new TypeToken<HashMap<String, String>>() { // from class: net.one97.paytm.smssdk.common.SmsSdkUtils$Companion$parseConfig$config$1
                }.getType());
                Objects.toString(map);
                return map == null ? new HashMap() : map;
            } catch (Exception unused) {
                return new HashMap();
            }
        }

        public final void f4bPf(boolean z10) {
            SmsSdkUtils.ivfTYNl = z10;
        }

        public final boolean fk0tr(String str) {
            String strJAM6dcNA = JQAVH.eszJ2B0a.jAM6dcNA();
            if (StringsKt.trim((CharSequence) strJAM6dcNA).toString().length() == 0) {
                strJAM6dcNA = "^(?![+]|91|0)(?![6-9]\\d{9}$).*";
            }
            c1pvtY();
            Boolean boolValueOf = str != null ? Boolean.valueOf(Pattern.compile(strJAM6dcNA).matcher(str).find()) : null;
            c1pvtY();
            if (str != null) {
                if (boolValueOf != null ? boolValueOf.booleanValue() : false) {
                    return true;
                }
            }
            return false;
        }

        public final boolean gA0EO(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (FtRxP0tp.dUI84() || FtRxP0tp.oZ7qYn()) {
                return net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(context).qLLw0g("isPersonalNumberCheckDisabled", false, false);
            }
            return false;
        }

        public final long jAM6dcNA(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            JSONObject jSONObjectEImdmIyv = eImdmIyv(context);
            String strMTWLV = mTWLV(context);
            if (jSONObjectEImdmIyv.has(strMTWLV)) {
                return jSONObjectEImdmIyv.getLong(strMTWLV);
            }
            net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
            if (c2013MY3jR.eszJ2B0a(context).rtsRj("sms_sync_time", 0L, false) != 0) {
                return c2013MY3jR.eszJ2B0a(context).rtsRj("sms_sync_time", 0L, false);
            }
            return 0L;
        }

        public final boolean jdF33N(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return jAM6dcNA(context) == 0;
        }

        public final void mK94T(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.animate().alpha(0.0f).setDuration(300L).start();
        }

        public final String mTWLV(Context context) {
            String strZ3luKc = Lx1jI.z3luKc(JQAVH.eszJ2B0a.mK94T(), "saving_data_in_map");
            Intrinsics.checkNotNullExpressionValue(strZ3luKc, "generateHashWithHmac256(...)");
            return strZ3luKc;
        }

        public final void myMyVU(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.animate().alpha(100.0f).setDuration(300L).start();
        }

        public final SmsReceiverData n84TFkA9(Context context, int i10, String str, int i11) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Object systemService = context.getSystemService("telephony_subscription_service");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
                SubscriptionManager subscriptionManager = (SubscriptionManager) systemService;
                if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0) {
                    return null;
                }
                SubscriptionInfo activeSubscriptionInfo = subscriptionManager.getActiveSubscriptionInfo(i10);
                Intrinsics.checkNotNull(activeSubscriptionInfo);
                return bsO5Vo(i10, activeSubscriptionInfo, str, i11);
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }

        public final boolean nyeBEo(int i10) {
            return CollectionsKt.listOf((Object[]) new Integer[]{401, 403, 410}).contains(Integer.valueOf(i10));
        }

        public final void oZ7qYn(Dialog dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: bn.XbU7b
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    SmsSdkUtils.Companion.dUI84(dialogInterface);
                }
            });
        }

        public final void osx7Pl0E(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            new AlertDialog.Builder(context).setTitle(XbU7b.permission_required).setMessage(XbU7b.permission_required_sms_description).setPositiveButton(XbU7b.open_settings, new DialogInterface.OnClickListener() { // from class: bn.W7Cnq5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    SmsSdkUtils.Companion.ivfTYNl(context, dialogInterface, i10);
                }
            }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
        }

        public final double oyaOvpOs(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (TextUtils.isEmpty(Lx1jI.sxIF4R1(context))) {
                return 0.0d;
            }
            try {
                String strSxIF4R1 = Lx1jI.sxIF4R1(context);
                Intrinsics.checkNotNullExpressionValue(strSxIF4R1, "getLongitudeFromPref(...)");
                return Double.parseDouble(strSxIF4R1);
            } catch (Exception e10) {
                e10.getMessage();
                return 0.0d;
            }
        }

        public final Animator.AnimatorListener q1ORKN(RFQ3AA8 fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return new MY3jR(fragment);
        }

        public final String qLLw0g() {
            return SmsSdkUtils.zDWsfFRp;
        }

        public final String rJCQt16(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }

        public final String rjljd6i() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final double rtsRj(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (TextUtils.isEmpty(Lx1jI.h50zL1N(context))) {
                return 0.0d;
            }
            try {
                String strH50zL1N = Lx1jI.h50zL1N(context);
                Intrinsics.checkNotNullExpressionValue(strH50zL1N, "getLatitudeFromPref(...)");
                return Double.parseDouble(strH50zL1N);
            } catch (Exception e10) {
                e10.getMessage();
                return 0.0d;
            }
        }

        public final p086cn.RFQ3AA8 sMxPLer(Context context) {
            String strMK94T;
            Intrinsics.checkNotNullParameter(context, "context");
            JQAVH jqavh = JQAVH.eszJ2B0a;
            if (jqavh.oyaOvpOs().getSSOToken() == null || (strMK94T = jqavh.mK94T()) == null || StringsKt.isBlank(strMK94T)) {
                return new p086cn.RFQ3AA8(false, "User not logged in.");
            }
            if (Lx1jI.j7Fl83(context)) {
                return new p086cn.RFQ3AA8(false, "User session is expired!");
            }
            if (Lx1jI.wzitIAJ8() < 23 || VVpVRy.eLbhX59K(context, "android.permission.READ_SMS")) {
                return !((Boolean) net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.dUI84(context, jqavh.qLLw0g()).getOrDefault("ocl.permission.universal.sms_read_consent", Boolean.FALSE)).booleanValue() ? new p086cn.RFQ3AA8(false, "Sms read consent not available.") : new p086cn.RFQ3AA8(true, null, 2, null);
            }
            return new p086cn.RFQ3AA8(false, "Read sms permission not given.");
        }

        public final void sgXstV(TextView textView, String errorText, Button button, TextView textView2) {
            Intrinsics.checkNotNullParameter(textView, "textView");
            Intrinsics.checkNotNullParameter(errorText, "errorText");
            textView.setText(errorText);
            textView.setVisibility(0);
            if (button != null) {
                Context context = button.getContext();
                button.setText(context != null ? context.getString(XbU7b.text_consent_failed_retry) : null);
            }
            if (textView2 != null) {
                textView2.setVisibility(4);
            }
        }

        public final Pair uTIfLNK0(List consentPrefArray, Context context) {
            Intrinsics.checkNotNullParameter(consentPrefArray, "consentPrefArray");
            Intrinsics.checkNotNullParameter(context, "context");
            Map mapIvfTYNl = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.ivfTYNl(context, consentPrefArray);
            ArrayList arrayList = new ArrayList();
            if (mapIvfTYNl == null || mapIvfTYNl.isEmpty()) {
                return new Pair(arrayList, Boolean.FALSE);
            }
            boolean z10 = false;
            for (Map.Entry entry : mapIvfTYNl.entrySet()) {
                if (mapIvfTYNl.containsKey(entry.getKey()) && Intrinsics.areEqual(mapIvfTYNl.get(entry.getKey()), Boolean.FALSE)) {
                    arrayList.add(entry.getKey());
                    if (((String) entry.getKey()).equals("ocl.permission.universal.sms_read_consent") && !eLbhX59K(context, "android.permission.READ_SMS")) {
                        z10 = true;
                    }
                } else if (((String) entry.getKey()).equals("ocl.permission.universal.sms_read_consent") && !eLbhX59K(context, "android.permission.READ_SMS")) {
                    arrayList.add(entry.getKey());
                    z10 = true;
                }
            }
            return new Pair(arrayList, Boolean.valueOf(z10));
        }

        public final boolean uYRSwDm() {
            return SmsSdkUtils.ivfTYNl;
        }

        public final boolean wtGiK9b(DialogInterface dialogInterface) {
            Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
            if (!(dialogInterface instanceof BottomSheetDialog)) {
                return false;
            }
            try {
                Field declaredField = dialogInterface.getClass().getDeclaredField("canceledOnTouchOutsideSet");
                Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                return declaredField.getBoolean(dialogInterface);
            } catch (Exception e10) {
                e10.getMessage();
                return false;
            }
        }

        public final Object ydGaB1bU(Continuation continuation) {
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
            vI3TfJlk.z3luKc();
            JQAVH.eszJ2B0a.oyaOvpOs().handleSessionExpired(new AAnYcst(vI3TfJlk));
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer;
        }

        public final Gson yxejkub() {
            return SmsSdkUtils.eLbhX59K;
        }

        public final boolean z3luKc(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return Lx1jI.rJZoEBN(context) && JQAVH.eszJ2B0a.oyaOvpOs().getBooleanFromGTM(p497q7.SFMiYa.KEY_DISABLE_CONSENT_DIALOG, true);
        }

        public final void zDWsfFRp(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String strMK94T = JQAVH.eszJ2B0a.mK94T();
            if (strMK94T == null || StringsKt.isBlank(strMK94T)) {
                return;
            }
            JSONObject jSONObjectCeTXybVl = ceTXybVl(context, jAM6dcNA(context));
            net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
            c2013MY3jR.eszJ2B0a(context).rjljd6i();
            c2013MY3jR.eszJ2B0a(context).wtGiK9b("key_resource_last_sync_time_map", jSONObjectCeTXybVl.toString(), false);
            c1pvtY();
        }

        public final int zPJpxWz(Context context, List list) {
            Intrinsics.checkNotNullParameter(context, "context");
            int i10 = 0;
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (Lx1jI.lAA5v0F(context, (String) it2.next())) {
                        i10++;
                    }
                }
            }
            return i10;
        }

        public Companion() {
        }
    }
}
