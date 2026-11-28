package net.one97.paytm.phoenix.util.deferredCheckout;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.CountDownTimer;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.utility.RoboTextView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.databinding.LayoutBusBookingDetailsBinding;
import net.one97.paytm.databinding.LayoutFlightBookingDetailsBinding;
import net.one97.paytm.databinding.LayoutTimerViewBinding;
import net.one97.paytm.databinding.LayoutTrainBookingDetailsBinding;
import net.one97.paytm.databinding.ViewFlightJourneyDetailsBinding;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.phoenix.util.CuakH3s9;
import net.one97.paytm.phoenix.util.deferredCheckout.TravelPhoenixPGCartReviewViewProvider;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class TravelPhoenixPGCartReviewViewProvider implements p082cj.MY3jR {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final int eLbhX59K = 8;
    public static String zDWsfFRp = TravelPhoenixPGCartReviewViewProvider.class.getName();
    public p082cj.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        BUS("Bus_PG_Review_H5"),
        TRAIN("Train_PG_Review_H5"),
        FLIGHT("Flight_PG_Review_H5");

        private final String uiComponent;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        public static final MY3jR Companion = new MY3jR(null);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final boolean eszJ2B0a(String uiComponentId) {
                Intrinsics.checkNotNullParameter(uiComponentId, "uiComponentId");
                for (AAnYcst aAnYcst : AAnYcst.values()) {
                    if (Intrinsics.areEqual(aAnYcst.getUiComponent(), uiComponentId)) {
                        return true;
                    }
                }
                return false;
            }

            public MY3jR() {
            }
        }

        AAnYcst(String str) {
            this.uiComponent = str;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final String getUiComponent() {
            return this.uiComponent;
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends CountDownTimer {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ LayoutTimerViewBinding eLbhX59K;
        public final /* synthetic */ TravelPhoenixPGCartReviewViewProvider eszJ2B0a;
        public final /* synthetic */ JSONObject zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(long j10, TravelPhoenixPGCartReviewViewProvider travelPhoenixPGCartReviewViewProvider, Context context, LayoutTimerViewBinding layoutTimerViewBinding, JSONObject jSONObject) {
            super(j10, 1000L);
            this.eszJ2B0a = travelPhoenixPGCartReviewViewProvider;
            this.aXYSYCVY = context;
            this.eLbhX59K = layoutTimerViewBinding;
            this.zDWsfFRp = jSONObject;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() throws JSONException {
            TravelPhoenixPGCartReviewViewProvider travelPhoenixPGCartReviewViewProvider = this.eszJ2B0a;
            Context context = this.aXYSYCVY;
            LayoutTimerViewBinding layoutTimerViewBinding = this.eLbhX59K;
            travelPhoenixPGCartReviewViewProvider.n84TFkA9(context, layoutTimerViewBinding, layoutTimerViewBinding.tvTimer, this.zDWsfFRp, null);
            p082cj.RFQ3AA8 rfq3aa8 = this.eszJ2B0a.eszJ2B0a;
            if (rfq3aa8 != null) {
                JSONObject jSONObjectPut = new JSONObject().put("action", "timed_out_for_payment");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                rfq3aa8.eszJ2B0a(jSONObjectPut);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            TravelPhoenixPGCartReviewViewProvider travelPhoenixPGCartReviewViewProvider = this.eszJ2B0a;
            Context context = this.aXYSYCVY;
            LayoutTimerViewBinding layoutTimerViewBinding = this.eLbhX59K;
            travelPhoenixPGCartReviewViewProvider.n84TFkA9(context, layoutTimerViewBinding, layoutTimerViewBinding.tvTimer, this.zDWsfFRp, Long.valueOf(j10));
        }
    }

    public static final void jAM6dcNA(TravelPhoenixPGCartReviewViewProvider travelPhoenixPGCartReviewViewProvider, View view) throws JSONException {
        p082cj.RFQ3AA8 rfq3aa8 = travelPhoenixPGCartReviewViewProvider.eszJ2B0a;
        if (rfq3aa8 != null) {
            JSONObject jSONObjectPut = new JSONObject().put("action", "view_details_clicked");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            rfq3aa8.eszJ2B0a(jSONObjectPut);
        }
    }

    public static final void mTWLV(TravelPhoenixPGCartReviewViewProvider travelPhoenixPGCartReviewViewProvider, View view) throws JSONException {
        p082cj.RFQ3AA8 rfq3aa8 = travelPhoenixPGCartReviewViewProvider.eszJ2B0a;
        if (rfq3aa8 != null) {
            JSONObject jSONObjectPut = new JSONObject().put("action", "view_details_clicked");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            rfq3aa8.eszJ2B0a(jSONObjectPut);
        }
    }

    public static final void uTIfLNK0(TravelPhoenixPGCartReviewViewProvider travelPhoenixPGCartReviewViewProvider, View view) throws JSONException {
        p082cj.RFQ3AA8 rfq3aa8 = travelPhoenixPGCartReviewViewProvider.eszJ2B0a;
        if (rfq3aa8 != null) {
            JSONObject jSONObjectPut = new JSONObject().put("action", "view_details_clicked");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            rfq3aa8.eszJ2B0a(jSONObjectPut);
        }
    }

    public static final Unit uYRSwDm(String pulseEventLabelString) {
        Intrinsics.checkNotNullParameter(pulseEventLabelString, "pulseEventLabelString");
        try {
            Object objFromJson = new Gson().fromJson(pulseEventLabelString, new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.phoenix.util.deferredCheckout.TravelPhoenixPGCartReviewViewProvider$initBusDetailsView$8$eventLabelMap$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            LNd998w.g6RGH0((Map) objFromJson, "custom_event", false, true, false);
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    @Override // p082cj.MY3jR
    public void aXYSYCVY(p082cj.RFQ3AA8 phoenixDeferredCheckoutBridgeResponse) {
        Intrinsics.checkNotNullParameter(phoenixDeferredCheckoutBridgeResponse, "phoenixDeferredCheckoutBridgeResponse");
        this.eszJ2B0a = phoenixDeferredCheckoutBridgeResponse;
    }

    public final void bsO5Vo(View view, Context context, String str) {
        String strReplace$default;
        int iELbhX59K;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(new float[]{Lx1jI.mTWLV(12.0f, context), Lx1jI.mTWLV(12.0f, context), Lx1jI.mTWLV(12.0f, context), Lx1jI.mTWLV(12.0f, context), 0.0f, 0.0f, 0.0f, 0.0f});
        if (str != null) {
            try {
                strReplace$default = StringsKt.replace$default(str, "#", "", false, 4, (Object) null);
            } catch (Exception unused) {
                iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_FFF8E1);
            }
        } else {
            strReplace$default = null;
        }
        iELbhX59K = Color.parseColor("#" + strReplace$default);
        gradientDrawable.setColor(iELbhX59K);
        view.setBackground(gradientDrawable);
    }

    @Override // p082cj.MY3jR
    public View eLbhX59K(Context pgContext, String uiComponentId, JSONObject uiComponentData) {
        Intrinsics.checkNotNullParameter(pgContext, "pgContext");
        Intrinsics.checkNotNullParameter(uiComponentId, "uiComponentId");
        Intrinsics.checkNotNullParameter(uiComponentData, "uiComponentData");
        if (Intrinsics.areEqual(uiComponentId, AAnYcst.FLIGHT.getUiComponent())) {
            LayoutFlightBookingDetailsBinding layoutFlightBookingDetailsBindingInflate = LayoutFlightBookingDetailsBinding.inflate(LayoutInflater.from(pgContext), null, false);
            Intrinsics.checkNotNullExpressionValue(layoutFlightBookingDetailsBindingInflate, "inflate(...)");
            yxejkub(layoutFlightBookingDetailsBindingInflate, pgContext, uiComponentData);
            return layoutFlightBookingDetailsBindingInflate.getRoot();
        }
        if (Intrinsics.areEqual(uiComponentId, AAnYcst.BUS.getUiComponent())) {
            LayoutBusBookingDetailsBinding layoutBusBookingDetailsBindingInflate = LayoutBusBookingDetailsBinding.inflate(LayoutInflater.from(pgContext), null, false);
            Intrinsics.checkNotNullExpressionValue(layoutBusBookingDetailsBindingInflate, "inflate(...)");
            q1ORKN(layoutBusBookingDetailsBindingInflate, pgContext, uiComponentData);
            return layoutBusBookingDetailsBindingInflate.getRoot();
        }
        if (!Intrinsics.areEqual(uiComponentId, AAnYcst.TRAIN.getUiComponent())) {
            return null;
        }
        LayoutTrainBookingDetailsBinding layoutTrainBookingDetailsBindingInflate = LayoutTrainBookingDetailsBinding.inflate(LayoutInflater.from(pgContext), null, false);
        Intrinsics.checkNotNullExpressionValue(layoutTrainBookingDetailsBindingInflate, "inflate(...)");
        rJCQt16(layoutTrainBookingDetailsBindingInflate, pgContext, uiComponentData);
        return layoutTrainBookingDetailsBindingInflate.getRoot();
    }

    @Override // p082cj.MY3jR
    public boolean eszJ2B0a(String uiComponentId) {
        Intrinsics.checkNotNullParameter(uiComponentId, "uiComponentId");
        return AAnYcst.Companion.eszJ2B0a(uiComponentId);
    }

    public final void n84TFkA9(Context context, LayoutTimerViewBinding layoutTimerViewBinding, RoboTextView roboTextView, JSONObject jSONObject, Long l10) {
        String strEszJ2B0a;
        if (l10 == null || (strEszJ2B0a = CuakH3s9.eszJ2B0a(l10.longValue())) == null) {
            strEszJ2B0a = "00:00";
        }
        String strOptString = jSONObject.optString(JourneyWidgetV2.KEY_TIMER_TEXT);
        if (strOptString == null) {
            strOptString = "";
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("timer_style");
        String strOptString2 = jSONObject.optString("timer_details_text");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        SpannableStringBuilder spannableStringBuilderQLLw0g = qLLw0g(context, strEszJ2B0a + strOptString + " ", jSONObjectOptJSONObject, strOptString2, jSONObject.optJSONObject("timer_details_style"));
        if (roboTextView != null) {
            roboTextView.setText(spannableStringBuilderQLLw0g);
            View root = layoutTimerViewBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("timer_style");
            bsO5Vo(root, context, jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString(Item.KEY_CTA_BG_COLOR) : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void oyaOvpOs(TextView textView, JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("font_weight");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String upperCase = strOptString.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            switch (upperCase.hashCode()) {
                case -2125451728:
                    if (upperCase.equals("ITALIC") && textView != null) {
                        textView.setTypeface(textView.getTypeface(), 2);
                    }
                    break;
                case 2044549:
                    if (upperCase.equals("BOLD")) {
                        if (textView != null) {
                            textView.setTypeface(textView.getTypeface(), 1);
                        }
                    }
                    break;
                case 1804446588:
                    if (upperCase.equals("REGULAR") && textView != null) {
                        textView.setTypeface(textView.getTypeface(), 0);
                    }
                    break;
                case 2051801476:
                    if (upperCase.equals("SEMI-BOLD")) {
                        if (textView != null) {
                            textView.setTypeface(textView.getTypeface(), 1);
                        }
                    }
                    break;
            }
            if (ExtensionsKt.isNotNullNotBlank(jSONObject.optString("color")) && textView != null) {
                try {
                    textView.setTextColor(Color.parseColor("#" + jSONObject.optString("color")));
                } catch (Exception unused) {
                }
            }
            if (!ExtensionsKt.isNotNullNotBlank(jSONObject.optString(Item.KEY_CTA_BG_COLOR)) || textView == null) {
                return;
            }
            try {
                textView.setBackgroundColor(Color.parseColor("#" + jSONObject.optString(Item.KEY_CTA_BG_COLOR)));
            } catch (Exception unused2) {
            }
        }
    }

    public final void q1ORKN(LayoutBusBookingDetailsBinding layoutBusBookingDetailsBinding, Context context, JSONObject jSONObject) {
        RoboTextView roboTextView = layoutBusBookingDetailsBinding.tvTitle;
        CuakH3s9.eLbhX59K(roboTextView, jSONObject.optString("header_text"));
        oyaOvpOs(roboTextView, jSONObject.optJSONObject("header_style"));
        if (jSONObject.optJSONObject("booking_details") != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("booking_details");
            RoboTextView roboTextView2 = layoutBusBookingDetailsBinding.tvSourceStation;
            CuakH3s9.eLbhX59K(roboTextView2, jSONObjectOptJSONObject.optString("source_station_text"));
            oyaOvpOs(roboTextView2, jSONObjectOptJSONObject.optJSONObject("src_des_text_style"));
            RoboTextView roboTextView3 = layoutBusBookingDetailsBinding.tvDestStation;
            CuakH3s9.eLbhX59K(roboTextView3, jSONObjectOptJSONObject.optString("destination_station_text"));
            oyaOvpOs(roboTextView3, jSONObjectOptJSONObject.optJSONObject("src_des_text_style"));
            RoboTextView roboTextView4 = layoutBusBookingDetailsBinding.tvDeptTime;
            CuakH3s9.eLbhX59K(roboTextView4, jSONObjectOptJSONObject.optString("source_timing_text"));
            oyaOvpOs(roboTextView4, jSONObjectOptJSONObject.optJSONObject("src_des_time_style"));
            RoboTextView roboTextView5 = layoutBusBookingDetailsBinding.tvArrivalTime;
            CuakH3s9.eLbhX59K(roboTextView5, jSONObjectOptJSONObject.optString("destination_timing_text"));
            oyaOvpOs(roboTextView5, jSONObjectOptJSONObject.optJSONObject("src_des_time_style"));
        }
        if (jSONObject.optJSONObject("timer") != null) {
            LayoutTimerViewBinding lytTimerView = layoutBusBookingDetailsBinding.lytTimerView;
            Intrinsics.checkNotNullExpressionValue(lytTimerView, "lytTimerView");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("timer");
            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject2, "optJSONObject(...)");
            sMxPLer(context, lytTimerView, jSONObjectOptJSONObject2);
        } else {
            layoutBusBookingDetailsBinding.lytTimerView.getRoot().setVisibility(8);
        }
        RoboTextView roboTextView6 = layoutBusBookingDetailsBinding.tvPassengerDetails;
        CuakH3s9.eLbhX59K(roboTextView6, jSONObject.optString("ticket_info"));
        oyaOvpOs(roboTextView6, jSONObject.optJSONObject("info_text_style"));
        RoboTextView roboTextView7 = layoutBusBookingDetailsBinding.tvViewDetails;
        CuakH3s9.eLbhX59K(roboTextView7, jSONObject.optString("view_details_text"));
        oyaOvpOs(roboTextView7, jSONObject.optJSONObject("view_details_style"));
        roboTextView7.setOnClickListener(new View.OnClickListener() { // from class: cj.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                TravelPhoenixPGCartReviewViewProvider.uTIfLNK0(this.njNibPNp, view);
            }
        });
        ExtensionsKt.isNotNullNotBlank(jSONObject.optString("pulseEvents"), new Function1() { // from class: cj.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TravelPhoenixPGCartReviewViewProvider.uYRSwDm((String) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public final SpannableStringBuilder qLLw0g(Context context, String str, JSONObject jSONObject, String str2, JSONObject jSONObject2) {
        String strReplace$default;
        int color;
        String strReplace$default2;
        int color2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("color");
                if (strOptString != null) {
                    strReplace$default = StringsKt.replace$default(strOptString, "#", "", false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                color = Color.parseColor("#" + strReplace$default);
            } catch (Exception unused) {
                color = context.getColor(R.color.color_FF9D00);
            }
        } else {
            strReplace$default = null;
            color = Color.parseColor("#" + strReplace$default);
        }
        if (jSONObject2 != null) {
            try {
                String strOptString2 = jSONObject2.optString("color");
                if (strOptString2 != null) {
                    strReplace$default2 = StringsKt.replace$default(strOptString2, "#", "", false, 4, (Object) null);
                } else {
                    strReplace$default2 = null;
                }
                color2 = Color.parseColor("#" + strReplace$default2);
            } catch (Exception unused2) {
                color2 = context.getColor(R.color.color_101010);
            }
        } else {
            strReplace$default2 = null;
            color2 = Color.parseColor("#" + strReplace$default2);
        }
        if (ExtensionsKt.isNotNullNotBlank(str)) {
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(CuakH3s9.aXYSYCVY(jSONObject != null ? jSONObject.optString("font_weight") : null), 0, spannableStringBuilder.length(), 33);
        }
        if (ExtensionsKt.isNotNullNotBlank(str2)) {
            int length = spannableStringBuilder.length() + 1;
            spannableStringBuilder.append((CharSequence) str2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color2), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(CuakH3s9.aXYSYCVY(jSONObject2 != null ? jSONObject2.optString("font_weight") : null), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void rJCQt16(LayoutTrainBookingDetailsBinding layoutTrainBookingDetailsBinding, Context context, JSONObject jSONObject) {
        int color;
        RoboTextView roboTextView = layoutTrainBookingDetailsBinding.tvTitle;
        CuakH3s9.eLbhX59K(roboTextView, jSONObject.optString("header_text"));
        oyaOvpOs(roboTextView, jSONObject.optJSONObject("header_style"));
        RoboTextView roboTextView2 = layoutTrainBookingDetailsBinding.tvTrainStatus;
        CuakH3s9.eLbhX59K(roboTextView2, jSONObject.optString("availability_text"));
        oyaOvpOs(roboTextView2, jSONObject.optJSONObject("availability_style"));
        Intrinsics.checkNotNull(roboTextView2);
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("availability_style");
            color = Color.parseColor("#" + (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(Item.KEY_CTA_BG_COLOR) : null));
        } catch (Exception unused) {
            color = R.color.color_21C179;
        }
        rtsRj(roboTextView2, context, R.drawable.bg_rounded_white_rect_5dp_radius, color);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("booking_details");
        if (jSONObjectOptJSONObject2 != null) {
            RoboTextView roboTextView3 = layoutTrainBookingDetailsBinding.tvSourceStation;
            CuakH3s9.eLbhX59K(roboTextView3, jSONObjectOptJSONObject2.optString("source_station_text"));
            oyaOvpOs(roboTextView3, jSONObjectOptJSONObject2.optJSONObject("src_des_text_style"));
            RoboTextView roboTextView4 = layoutTrainBookingDetailsBinding.tvDestStation;
            CuakH3s9.eLbhX59K(roboTextView4, jSONObjectOptJSONObject2.optString("destination_station_text"));
            oyaOvpOs(roboTextView4, jSONObjectOptJSONObject2.optJSONObject("src_des_text_style"));
            RoboTextView roboTextView5 = layoutTrainBookingDetailsBinding.tvDeptTime;
            CuakH3s9.eLbhX59K(roboTextView5, jSONObjectOptJSONObject2.optString("source_timing_text"));
            oyaOvpOs(roboTextView5, jSONObjectOptJSONObject2.optJSONObject("src_des_time_style"));
            RoboTextView roboTextView6 = layoutTrainBookingDetailsBinding.tvArrivalTime;
            CuakH3s9.eLbhX59K(roboTextView6, jSONObjectOptJSONObject2.optString("destination_timing_text"));
            oyaOvpOs(roboTextView6, jSONObjectOptJSONObject2.optJSONObject("src_des_time_style"));
        }
        if (jSONObject.optJSONObject("timer") != null) {
            LayoutTimerViewBinding lytTimerView = layoutTrainBookingDetailsBinding.lytTimerView;
            Intrinsics.checkNotNullExpressionValue(lytTimerView, "lytTimerView");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("timer");
            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject3, "optJSONObject(...)");
            sMxPLer(context, lytTimerView, jSONObjectOptJSONObject3);
        } else {
            layoutTrainBookingDetailsBinding.lytTimerView.getRoot().setVisibility(8);
        }
        RoboTextView roboTextView7 = layoutTrainBookingDetailsBinding.tvPassengerDetails;
        CuakH3s9.eLbhX59K(roboTextView7, jSONObject.optString("ticket_info"));
        oyaOvpOs(roboTextView7, jSONObject.optJSONObject("info_text_style"));
        layoutTrainBookingDetailsBinding.tvInfoText.setVisibility(8);
        RoboTextView roboTextView8 = layoutTrainBookingDetailsBinding.tvViewDetails;
        CuakH3s9.eLbhX59K(roboTextView8, jSONObject.optString("view_details_text"));
        oyaOvpOs(roboTextView8, jSONObject.optJSONObject("view_details_style"));
        roboTextView8.setOnClickListener(new View.OnClickListener() { // from class: cj.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                TravelPhoenixPGCartReviewViewProvider.jAM6dcNA(this.njNibPNp, view);
            }
        });
    }

    public final void rtsRj(View view, Context context, int i10, int i11) {
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context, i10);
        if (drawableOsx7Pl0E != null) {
            try {
                Drawable drawableJAM6dcNA = kvnq9ju.MY3jR.jAM6dcNA(drawableOsx7Pl0E);
                Intrinsics.checkNotNullExpressionValue(drawableJAM6dcNA, "wrap(...)");
                kvnq9ju.MY3jR.uYRSwDm(drawableJAM6dcNA, i11);
                view.setBackground(drawableJAM6dcNA);
            } catch (Exception unused) {
                view.setBackground(drawableOsx7Pl0E);
            }
        }
    }

    public final void sMxPLer(Context context, LayoutTimerViewBinding layoutTimerViewBinding, JSONObject jSONObject) {
        if (ExtensionsKt.isNotNullNotBlank(jSONObject.optString("timer_img_url"))) {
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), jSONObject.optString("timer_img_url"), null, 2, null), layoutTimerViewBinding.ivTimer, null, 2, null);
            layoutTimerViewBinding.ivTimer.setVisibility(0);
        } else {
            layoutTimerViewBinding.ivTimer.setVisibility(8);
        }
        new RFQ3AA8(jSONObject.optLong("timer_duration") - (System.currentTimeMillis() - jSONObject.optLong("start_time_stamp")), this, context, layoutTimerViewBinding, jSONObject).start();
    }

    public final void yxejkub(LayoutFlightBookingDetailsBinding layoutFlightBookingDetailsBinding, Context context, JSONObject jSONObject) {
        if (jSONObject.optJSONObject("timer") != null) {
            LayoutTimerViewBinding lytTimerView = layoutFlightBookingDetailsBinding.lytTimerView;
            Intrinsics.checkNotNullExpressionValue(lytTimerView, "lytTimerView");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("timer");
            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
            sMxPLer(context, lytTimerView, jSONObjectOptJSONObject);
        } else {
            layoutFlightBookingDetailsBinding.lytTimerView.getRoot().setVisibility(8);
        }
        LinearLayout linearLayout = layoutFlightBookingDetailsBinding.lytStationDetails;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("onward");
        if (jSONObjectOptJSONObject2 != null) {
            String strOptString = jSONObjectOptJSONObject2.optString("source_station_text");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (strOptString.length() > 0) {
                String strOptString2 = jSONObjectOptJSONObject2.optString("destination_station_text");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                if (strOptString2.length() > 0) {
                    linearLayout.addView(zPJpxWz(context, jSONObjectOptJSONObject2));
                }
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("return");
        if (jSONObjectOptJSONObject3 != null) {
            String strOptString3 = jSONObjectOptJSONObject3.optString("source_station_text");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            if (strOptString3.length() > 0) {
                String strOptString4 = jSONObjectOptJSONObject3.optString("destination_station_text");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                if (strOptString4.length() > 0) {
                    linearLayout.addView(zPJpxWz(context, jSONObjectOptJSONObject3));
                }
            }
        }
        RoboTextView roboTextView = layoutFlightBookingDetailsBinding.tvPassengerDetails;
        CuakH3s9.eLbhX59K(roboTextView, jSONObject.optString("ticket_info"));
        oyaOvpOs(roboTextView, jSONObject.optJSONObject("info_text_style"));
        RoboTextView roboTextView2 = layoutFlightBookingDetailsBinding.tvConvfeeDetails;
        if (ExtensionsKt.isNotNullNotBlank(jSONObject.optString("convenience_info"))) {
            roboTextView2.setText(jSONObject.optString("convenience_info"));
            oyaOvpOs(roboTextView2, jSONObject.optJSONObject("info_text_style"));
        } else {
            roboTextView2.getLayoutParams().height = 0;
        }
        RoboTextView roboTextView3 = layoutFlightBookingDetailsBinding.tvViewDetails;
        CuakH3s9.eLbhX59K(roboTextView3, jSONObject.optString("view_details_text"));
        oyaOvpOs(roboTextView3, jSONObject.optJSONObject("view_details_style"));
        roboTextView3.setOnClickListener(new View.OnClickListener() { // from class: cj.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                TravelPhoenixPGCartReviewViewProvider.mTWLV(this.njNibPNp, view);
            }
        });
    }

    public final View zPJpxWz(Context context, JSONObject jSONObject) {
        ViewFlightJourneyDetailsBinding viewFlightJourneyDetailsBindingInflate = ViewFlightJourneyDetailsBinding.inflate(LayoutInflater.from(context), null, false);
        Intrinsics.checkNotNullExpressionValue(viewFlightJourneyDetailsBindingInflate, "inflate(...)");
        if (ExtensionsKt.isNotNullNotBlank(jSONObject.optString("flight_img_url"))) {
            VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = VVpVRy.dhljW.eszJ2B0a(context);
            String strOptString = jSONObject.optString("flight_img_url");
            if (strOptString == null) {
                strOptString = "";
            }
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.oZuW0(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, strOptString, null, 2, null), "FLIGHT", null, 2, null), viewFlightJourneyDetailsBindingInflate.ivFlightIcon, null, 2, null);
        } else {
            ImageView ivFlightIcon = viewFlightJourneyDetailsBindingInflate.ivFlightIcon;
            Intrinsics.checkNotNullExpressionValue(ivFlightIcon, "ivFlightIcon");
            net.one97.paytm.pluginupi.common.utils.ExtensionsKt.eImdmIyv(ivFlightIcon, 0);
        }
        RoboTextView roboTextView = viewFlightJourneyDetailsBindingInflate.tvSourceStationName;
        CuakH3s9.eLbhX59K(roboTextView, jSONObject.optString("source_station_text"));
        oyaOvpOs(roboTextView, jSONObject.optJSONObject("src_des_text_style"));
        RoboTextView roboTextView2 = viewFlightJourneyDetailsBindingInflate.tvSourceStationTime;
        CuakH3s9.eLbhX59K(roboTextView2, jSONObject.optString("source_timing_text"));
        oyaOvpOs(roboTextView2, jSONObject.optJSONObject("src_des_time_style"));
        RoboTextView roboTextView3 = viewFlightJourneyDetailsBindingInflate.tvDestStationName;
        CuakH3s9.eLbhX59K(roboTextView3, jSONObject.optString("destination_station_text"));
        oyaOvpOs(roboTextView3, jSONObject.optJSONObject("src_des_text_style"));
        RoboTextView roboTextView4 = viewFlightJourneyDetailsBindingInflate.tvDestStationTime;
        CuakH3s9.eLbhX59K(roboTextView4, jSONObject.optString("destination_timing_text"));
        oyaOvpOs(roboTextView4, jSONObject.optJSONObject("src_des_time_style"));
        if (ExtensionsKt.isNotNullNotBlank(jSONObject.optString("stop_text"))) {
            viewFlightJourneyDetailsBindingInflate.viewNonStop.setVisibility(8);
            ConstraintLayout constraintLayout = viewFlightJourneyDetailsBindingInflate.viewWithStop;
            constraintLayout.setVisibility(0);
            RoboTextView roboTextView5 = viewFlightJourneyDetailsBindingInflate.tvStop;
            roboTextView5.setText(jSONObject.optString("stop_text"));
            oyaOvpOs(roboTextView5, jSONObject.optJSONObject("stop_text_style"));
            Intrinsics.checkNotNull(constraintLayout);
        } else {
            viewFlightJourneyDetailsBindingInflate.viewNonStop.setVisibility(0);
            viewFlightJourneyDetailsBindingInflate.viewWithStop.setVisibility(8);
        }
        View root = viewFlightJourneyDetailsBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // p082cj.MY3jR
    public void onResumeCallBack() {
    }

    @Override // p082cj.MY3jR
    public void onStopCallBack() {
    }
}
