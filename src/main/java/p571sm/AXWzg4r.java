package p571sm;

import Mp.XbU7b;
import Yc.W7Cnq5;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.camera2.internal.compat.GU39Hcg;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.referral.activity.ReferralDashboardLandingActivity;
import net.one97.paytm.referral.customcomponent.AnimatedExpandableListView;
import net.one97.paytm.referral.model.Bv3FS;
import net.one97.paytm.referral.model.H8UuVVi;
import net.one97.paytm.referral.model.SFMiYa;
import net.one97.paytm.referral.model.VVpVRy;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.referral.utility.Lx1jI;
import net.one97.paytm.referral.viewmodel.ReferralDashboardViewModel;
import net.one97.paytm.vipcashback.helper.HicDZW;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AXWzg4r extends AnimatedExpandableListView.MY3jR {
    public ArrayList dUI84;
    public ArrayList ivfTYNl;
    public ReferralDashboardViewModel oZ7qYn;
    public Function3 osx7Pl0E;
    public boolean rjljd6i;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst {
        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements B7.RFQ3AA8 {
        public final /* synthetic */ SFMiYa aXYSYCVY;
        public final /* synthetic */ ImageView eLbhX59K;
        public final /* synthetic */ AppCompatTextView eszJ2B0a;

        public LNd998w(AppCompatTextView appCompatTextView, SFMiYa sFMiYa, ImageView imageView) {
            this.eszJ2B0a = appCompatTextView;
            this.aXYSYCVY = sFMiYa;
            this.eLbhX59K = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eLbhX59K.setVisibility(0);
            this.eszJ2B0a.setVisibility(4);
            this.eLbhX59K.setImageDrawable(drawable);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.setVisibility(0);
            String refereeNameInitials = this.aXYSYCVY.getRefereeNameInitials();
            if (refereeNameInitials != null && !StringsKt.isBlank(refereeNameInitials)) {
                this.eLbhX59K.setVisibility(4);
                this.eszJ2B0a.setText(this.aXYSYCVY.getRefereeNameInitials());
            } else {
                this.eLbhX59K.setVisibility(0);
                this.eszJ2B0a.setText("");
                ImageView imageView = this.eLbhX59K;
                imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(imageView.getContext(), XbU7b.ic_referral_referee_no_image));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR {
        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ClickableSpan {
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ int vo5p9AUA;

        public N1vNRFSd(int i10, int i11) {
            this.vo5p9AUA = i10;
            this.gmzPK = i11;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            AXWzg4r.this.sMxPLer().invoke(Integer.valueOf(this.vo5p9AUA), Integer.valueOf(GU39Hcg.CAMERA_UNAVAILABLE_DO_NOT_DISTURB), "");
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.checkNotNullParameter(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(this.gmzPK);
            ds2.setUnderlineText(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 {
        public RFQ3AA8() {
        }
    }

    public AXWzg4r(ArrayList refereeDashboardInfoList, Function3 getClickEvent, ArrayList contactList, ReferralDashboardViewModel referralDashboardViewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(refereeDashboardInfoList, "refereeDashboardInfoList");
        Intrinsics.checkNotNullParameter(getClickEvent, "getClickEvent");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(referralDashboardViewModel, "referralDashboardViewModel");
        this.ivfTYNl = refereeDashboardInfoList;
        this.osx7Pl0E = getClickEvent;
        this.dUI84 = contactList;
        this.oZ7qYn = referralDashboardViewModel;
        this.rjljd6i = z10;
    }

    public static final void c1pvtY(AXWzg4r aXWzg4r, int i10, View view) {
        aXWzg4r.osx7Pl0E.invoke(Integer.valueOf(i10), 10006, "");
    }

    public static final void eImdmIyv(TextView textView, View view) {
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(textView.getContext(), Tp.N1vNRFSd.eszJ2B0a.e13FQ6());
    }

    public static final void egsKh(AXWzg4r aXWzg4r, int i10, View view) {
        aXWzg4r.osx7Pl0E.invoke(Integer.valueOf(i10), 10005, "");
    }

    public static final void fk0tr(View view, View view2) {
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(view.getContext(), Tp.N1vNRFSd.eszJ2B0a.e13FQ6());
    }

    public static final void gA0EO(TextView textView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        textView.setScaleX(((Float) animatedValue).floatValue());
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        textView.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void jdF33N(AppCompatImageView appCompatImageView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        appCompatImageView.setScaleX(((Float) animatedValue).floatValue());
        Object animatedValue2 = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        appCompatImageView.setScaleY(((Float) animatedValue2).floatValue());
    }

    public static final void nyeBEo(AXWzg4r aXWzg4r, SFMiYa sFMiYa, Bv3FS bv3FS, SpannableStringBuilder spannableStringBuilder, View view, View view2) {
        String ctaText;
        VVpVRy attributeData;
        String description;
        String deeplink;
        String deeplink2;
        VVpVRy attributeData2;
        Function3 function3 = aXWzg4r.osx7Pl0E;
        Integer numValueOf = Integer.valueOf(aXWzg4r.ivfTYNl.indexOf(sFMiYa));
        String str = "";
        if (bv3FS == null || (attributeData2 = bv3FS.getAttributeData()) == null || (ctaText = attributeData2.getCtaText()) == null) {
            ctaText = "";
        }
        function3.invoke(numValueOf, 10004, ctaText);
        if (Intrinsics.areEqual(spannableStringBuilder, new SpannableStringBuilder("")) || bv3FS == null || (attributeData = bv3FS.getAttributeData()) == null || (description = attributeData.getDescription()) == null) {
            return;
        }
        if (aXWzg4r.rjljd6i) {
            String sanitizedNumber = sFMiYa.getSanitizedNumber();
            Intrinsics.checkNotNullExpressionValue(sanitizedNumber, "getSanitizedNumber(...)");
            if (sanitizedNumber.length() > 0) {
                String sanitizedNumber2 = sFMiYa.getSanitizedNumber();
                Intrinsics.checkNotNullExpressionValue(sanitizedNumber2, "getSanitizedNumber(...)");
                if (StringsKt.startsWith$default(sanitizedNumber2, "+91", false, 2, (Object) null) && sFMiYa.getSanitizedNumber().length() == 13) {
                    Lx1jI lx1jI = Lx1jI.eszJ2B0a;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String sanitizedNumber3 = sFMiYa.getSanitizedNumber();
                    Intrinsics.checkNotNullExpressionValue(sanitizedNumber3, "getSanitizedNumber(...)");
                    VVpVRy attributeData3 = bv3FS.getAttributeData();
                    if (attributeData3 != null && (deeplink2 = attributeData3.getDeeplink()) != null) {
                        str = deeplink2;
                    }
                    lx1jI.uTIfLNK0(context, sanitizedNumber3, description + " " + str);
                    return;
                }
            }
        }
        HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        Context context2 = view.getContext();
        String refereeId = sFMiYa.getRefereeId();
        VVpVRy attributeData4 = bv3FS.getAttributeData();
        if (attributeData4 != null && (deeplink = attributeData4.getDeeplink()) != null) {
            str = deeplink;
        }
        hicDZWELbhX59K.invokeChatForReferral(context2, refereeId, description + " " + str, sFMiYa.getRefereeName());
    }

    public final SpannableStringBuilder bsO5Vo(Bv3FS bv3FS, Context context) {
        if (bv3FS.getRedeemed() >= bv3FS.getMaxCount()) {
            return new SpannableStringBuilder("");
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableStringBuilder.length();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Yc.XbU7b.eszJ2B0a.aXYSYCVY(context, Mp.RFQ3AA8.textNeutralStrong, ""));
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(bv3FS.getRedeemed()));
        spannableStringBuilder.setSpan(foregroundColorSpan, length2, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) (" / " + bv3FS.getMaxCount()));
        Intrinsics.checkNotNull(spannableStringBuilderAppend);
        return spannableStringBuilderAppend;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0008  */
    public final void ceTXybVl(SFMiYa sFMiYa, CardView cardView, AppCompatTextView appCompatTextView) {
        String refereeName;
        if (sFMiYa != null) {
            try {
                refereeName = sFMiYa.getRefereeName();
                if (refereeName == null) {
                    refereeName = "";
                }
            } catch (Exception unused) {
                cardView.setCardBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(cardView.getContext(), Mp.LNd998w.color_51768d));
                return;
            }
        } else {
            refereeName = "";
        }
        Pair pairZDWsfFRp = W7Cnq5.zDWsfFRp(refereeName);
        cardView.setCardBackgroundColor(((Number) pairZDWsfFRp.getFirst()).intValue());
        appCompatTextView.setTextColor(((Number) pairZDWsfFRp.getSecond()).intValue());
    }

    public final void d3penA(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.dUI84 = arrayList;
    }

    public final View eTQUrp(final View view, final Bv3FS bv3FS, final SFMiYa sFMiYa, boolean z10) {
        String displayName;
        String value;
        String string;
        HashMap<String, H8UuVVi> attributeMap;
        HashMap<String, H8UuVVi> attributeMap2;
        H8UuVVi h8UuVVi;
        view.findViewById(Mp.W7Cnq5.iyrrsActiveBottomLine).setVisibility(z10 ? 0 : 8);
        int i10 = Mp.W7Cnq5.referral_active_payment_type;
        TextView textView = (TextView) view.findViewById(i10);
        if (bv3FS == null || (displayName = bv3FS.getDisplayName()) == null) {
            displayName = "";
        }
        textView.setText(displayName);
        int maxCount = bv3FS.getMaxCount() - bv3FS.getRedeemed();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final SpannableStringBuilder spannableStringBuilderBsO5Vo = bsO5Vo(bv3FS, context);
        if (maxCount > 1) {
            view.getContext().getString(Mp.HicDZW.referral_dashboard_tasks);
        } else if (maxCount == 1) {
            view.getContext().getString(Mp.HicDZW.referral_dashboard_task);
        }
        int i11 = Mp.W7Cnq5.referral_active_payment_reminder_link;
        TextView textView2 = (TextView) view.findViewById(i11);
        if (Intrinsics.areEqual(spannableStringBuilderBsO5Vo, new SpannableStringBuilder(""))) {
            textView2.setText(textView2.getContext().getString(Mp.HicDZW.referral_active_item_done_text));
            textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), Mp.LNd998w.color_27AE5F));
        } else {
            textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), Mp.LNd998w.color_00B8F5));
            textView2.setText(bv3FS.getAttributeData().getCtaText());
        }
        if (CommonUtility.eszJ2B0a.wZvYQ()) {
            textView2.setVisibility(!Intrinsics.areEqual(spannableStringBuilderBsO5Vo, new SpannableStringBuilder("")) ? 8 : 0);
        } else {
            textView2.setVisibility(0);
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: sm.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AXWzg4r.nyeBEo(this.njNibPNp, sFMiYa, bv3FS, spannableStringBuilderBsO5Vo, view, view2);
            }
        });
        ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.referralTabColletibleRowRoot)).setOnClickListener(new View.OnClickListener() { // from class: sm.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AXWzg4r.wtGiK9b(view2);
            }
        });
        bv3FS.getRedeemed();
        bv3FS.getMaxCount();
        VVpVRy attributeData = bv3FS.getAttributeData();
        if (attributeData == null || (attributeMap = attributeData.getAttributeMap()) == null || !attributeMap.containsKey("winning_description")) {
            value = "";
        } else {
            VVpVRy attributeData2 = bv3FS.getAttributeData();
            value = (attributeData2 == null || (attributeMap2 = attributeData2.getAttributeMap()) == null || (h8UuVVi = attributeMap2.get("winning_description")) == null) ? null : h8UuVVi.getValue();
        }
        if (value == null) {
            value = "";
        }
        if (Intrinsics.areEqual(spannableStringBuilderBsO5Vo, new SpannableStringBuilder(""))) {
            CardView cardView = (CardView) view.findViewById(Mp.W7Cnq5.referral_payment_background_card);
            Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
            cardView.setCardBackgroundColor(xbU7b.eLbhX59K(view, Mp.RFQ3AA8.backgroundPositiveWeak));
            TextView textView3 = (TextView) view.findViewById(i10);
            int i12 = Mp.RFQ3AA8.textUniversalInverseStrong;
            textView3.setTextColor(xbU7b.eLbhX59K(view, i12));
            ((TextView) view.findViewById(Mp.W7Cnq5.referral_active_gratification_message)).setTextColor(xbU7b.eLbhX59K(view, i12));
            ((TextView) view.findViewById(Mp.W7Cnq5.referral_active_gratification_value)).setTextColor(xbU7b.eLbhX59K(view, i12));
            ((TextView) view.findViewById(Mp.W7Cnq5.referral_payment_count_text)).setVisibility(8);
            ((CardView) view.findViewById(Mp.W7Cnq5.referral_payment_count)).setCardBackgroundColor(xbU7b.eLbhX59K(view, Mp.RFQ3AA8.iconUniversalStrong));
            final AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(Mp.W7Cnq5.referral_payment_image);
            appCompatImageView.setVisibility(0);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.5f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sm.SFMiYa
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AXWzg4r.jdF33N(appCompatImageView, valueAnimator);
                }
            });
            valueAnimatorOfFloat.setRepeatCount(1);
            valueAnimatorOfFloat.setRepeatMode(2);
            oyaOvpOs(valueAnimatorOfFloat, bv3FS);
            string = view.getContext().getString(Mp.HicDZW.gratification_prefix_completed);
        } else {
            CardView cardView2 = (CardView) view.findViewById(Mp.W7Cnq5.referral_payment_background_card);
            Yc.XbU7b xbU7b2 = Yc.XbU7b.eszJ2B0a;
            cardView2.setCardBackgroundColor(xbU7b2.eLbhX59K(view, Mp.RFQ3AA8.backgroundOffsetWeak));
            ((CardView) view.findViewById(Mp.W7Cnq5.referral_payment_count)).setCardBackgroundColor(xbU7b2.eLbhX59K(view, Mp.RFQ3AA8.surface1));
            ((AppCompatImageView) view.findViewById(Mp.W7Cnq5.referral_payment_image)).setVisibility(8);
            TextView textView4 = (TextView) view.findViewById(i10);
            int i13 = Mp.RFQ3AA8.textNeutralStrong;
            textView4.setTextColor(xbU7b2.eLbhX59K(view, i13));
            ((TextView) view.findViewById(Mp.W7Cnq5.referral_active_gratification_message)).setTextColor(xbU7b2.eLbhX59K(view, i13));
            ((TextView) view.findViewById(Mp.W7Cnq5.referral_active_gratification_value)).setTextColor(xbU7b2.eLbhX59K(view, i13));
            string = view.getContext().getString(Mp.HicDZW.gratification_prefix_pending);
            final TextView textView5 = (TextView) view.findViewById(Mp.W7Cnq5.referral_payment_count_text);
            textView5.setText(spannableStringBuilderBsO5Vo);
            textView5.setVisibility(0);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 1.5f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sm.U080F
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AXWzg4r.gA0EO(textView5, valueAnimator);
                }
            });
            valueAnimatorOfFloat2.setRepeatCount(1);
            valueAnimatorOfFloat2.setRepeatMode(2);
            oyaOvpOs(valueAnimatorOfFloat2, bv3FS);
        }
        TextView textView6 = (TextView) view.findViewById(Mp.W7Cnq5.referral_active_gratification_message);
        textView6.setText(string);
        TextView textView7 = (TextView) view.findViewById(Mp.W7Cnq5.referral_active_gratification_value);
        textView7.setText(value);
        if (StringsKt.contains((CharSequence) value, (CharSequence) "Scratch Card", true)) {
            textView6.setText(view.getContext().getString(Mp.HicDZW.gratification_prefix_pending_scratch_card));
            TextView textView8 = (TextView) view.findViewById(i11);
            textView8.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), Mp.LNd998w.color_00B8F5));
            textView8.setText(view.getContext().getString(Mp.HicDZW.referral_dashboard_claim_now));
            textView8.setOnClickListener(new View.OnClickListener() { // from class: sm.VI3TfJlk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AXWzg4r.fk0tr(view, view2);
                }
            });
        }
        if (StringsKt.contains((CharSequence) value, (CharSequence) "Contact Support", true)) {
            TextView textView9 = (TextView) view.findViewById(Mp.W7Cnq5.iyrrsDate);
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
            textView6.setText(textView6.getContext().getString(Mp.HicDZW.referral_dashboard_reward_failed));
            textView7.setText(value);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            myMyVU(context2);
        }
        if (StringsKt.contains((CharSequence) value, (CharSequence) "Rewards in progress", true)) {
            textView6.setVisibility(8);
            textView7.setText(value);
        }
        if (!StringsKt.contains((CharSequence) value, (CharSequence) "Rewards Expired", true) && !StringsKt.contains((CharSequence) value, (CharSequence) "Reward Expired", true)) {
            return view;
        }
        textView6.setVisibility(8);
        textView7.setVisibility(8);
        TextView textView10 = (TextView) view.findViewById(i11);
        textView10.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), Mp.LNd998w.color_101010));
        textView10.setText(textView6.getContext().getString(Mp.HicDZW.gratification_rewards_expired));
        return view;
    }

    public final void f4bPf(int i10, boolean z10) {
        ((SFMiYa) this.ivfTYNl.get(i10)).setCollectibleListShown(Boolean.valueOf(z10));
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i10, int i11) {
        Bv3FS bv3FS = ((SFMiYa) this.ivfTYNl.get(i10)).getCollectibleList().get(i11);
        Intrinsics.checkNotNullExpressionValue(bv3FS, "get(...)");
        return bv3FS;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i10, int i11) {
        return i11;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i10) {
        if (i10 >= this.ivfTYNl.size()) {
            return this.dUI84;
        }
        Object obj = this.ivfTYNl.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Serializable) obj;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        ArrayList arrayList = this.dUI84;
        return (arrayList == null || arrayList.isEmpty()) ? this.ivfTYNl.size() : this.ivfTYNl.size() + 1;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i10) {
        return i10;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.widget.ExpandableListAdapter
    public View getGroupView(final int i10, boolean z10, View view, ViewGroup viewGroup) throws IOException {
        View viewInflate;
        int i11;
        int i12;
        String referralReward;
        ArrayList<Bv3FS> collectibleList;
        View viewInflate2;
        Context context;
        int i13;
        String referralRewardRemaining;
        View viewInflate3;
        if (i10 >= this.ivfTYNl.size()) {
            if (view == null || !(view.getTag() instanceof AAnYcst)) {
                viewInflate3 = LayoutInflater.from(viewGroup != null ? viewGroup.getContext() : null).inflate(Mp.GU39Hcg.item_dashboard_refer_row, viewGroup, false);
            } else {
                viewInflate3 = view;
            }
            viewInflate3.setTag(new AAnYcst());
            RecyclerView recyclerView = (RecyclerView) viewInflate3.findViewById(Mp.W7Cnq5.rvDReferRowList);
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new GridLayoutManager(viewInflate3.getContext(), 4));
                recyclerView.setAdapter(new Jg4Z0Io9(this.dUI84, this.osx7Pl0E, this.oZ7qYn));
                recyclerView.setNestedScrollingEnabled(false);
            }
            Intrinsics.checkNotNull(viewInflate3);
            return viewInflate3;
        }
        CharSequence charSequenceAppend = "";
        if (this.rjljd6i && (collectibleList = ((SFMiYa) this.ivfTYNl.get(i10)).getCollectibleList()) != null && !collectibleList.isEmpty()) {
            if (view == null || !(view.getTag() instanceof MY3jR)) {
                viewInflate2 = LayoutInflater.from(viewGroup != null ? viewGroup.getContext() : null).inflate(Mp.GU39Hcg.referral_dashboard_active_item_row, viewGroup, false);
            } else {
                viewInflate2 = view;
            }
            viewInflate2.setTag(new MY3jR());
            Object obj = this.ivfTYNl.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            SFMiYa sFMiYa = (SFMiYa) obj;
            TextView textView = (TextView) viewInflate2.findViewById(Mp.W7Cnq5.tv_contact_name);
            String refereeName = sFMiYa.getRefereeName();
            if (refereeName == null) {
                refereeName = "";
            }
            textView.setText(refereeName);
            View viewFindViewById = viewInflate2.findViewById(Mp.W7Cnq5.iyrrsActiveBottomLine);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (sFMiYa.getCollectibleListShown().booleanValue()) {
                viewFindViewById.setVisibility(4);
                marginLayoutParams.setMargins(0, 0, 0, 0);
            } else {
                marginLayoutParams.setMargins(0, 24, 0, 0);
                viewFindViewById.setVisibility(0);
            }
            int i14 = sFMiYa.getCollectibleListShown().booleanValue() ? XbU7b.expand_icon : XbU7b.collapse_icon;
            ImageView imageView = (ImageView) viewInflate2.findViewById(Mp.W7Cnq5.collapseIcon);
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(viewInflate2.getContext(), i14));
            ArrayList<Bv3FS> collectibleList2 = sFMiYa.getCollectibleList();
            imageView.setVisibility((collectibleList2 == null || collectibleList2.isEmpty()) ? 8 : 0);
            TextView textView2 = (TextView) viewInflate2.findViewById(Mp.W7Cnq5.referralDetailsText);
            ArrayList<Bv3FS> collectibleList3 = sFMiYa.getCollectibleList();
            textView2.setVisibility((collectibleList3 == null || collectibleList3.isEmpty()) ? 8 : 0);
            String referralRewardRemaining2 = sFMiYa.getReferralRewardRemaining();
            textView2.setText((referralRewardRemaining2 == null || referralRewardRemaining2.length() == 0) ? "" : sFMiYa.getReferralRewardRemaining());
            TextView textView3 = (TextView) viewInflate2.findViewById(Mp.W7Cnq5.tv_contact_gratification);
            String activeReferralInfoMessageMilestones = sFMiYa.getActiveReferralInfoMessageMilestones();
            if (activeReferralInfoMessageMilestones != null && activeReferralInfoMessageMilestones.length() != 0 && (referralRewardRemaining = sFMiYa.getReferralRewardRemaining()) != null && referralRewardRemaining.length() != 0) {
                String activeReferralInfoMessageMilestones2 = sFMiYa.getActiveReferralInfoMessageMilestones();
                Intrinsics.checkNotNullExpressionValue(activeReferralInfoMessageMilestones2, "getActiveReferralInfoMessageMilestones(...)");
                Triple tripleMK94T = mK94T(activeReferralInfoMessageMilestones2);
                String str = (String) tripleMK94T.component1();
                Object objComponent2 = tripleMK94T.component2();
                String str2 = (String) tripleMK94T.component3();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(viewInflate2.getContext(), Mp.LNd998w.color_27AE5F));
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) objComponent2);
                spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
                charSequenceAppend = spannableStringBuilder.append((CharSequence) str2);
            }
            textView3.setText(charSequenceAppend);
            String expired_at = sFMiYa.getExpired_at();
            if (expired_at != null) {
                String strRrOpSI = CommonMethods.eszJ2B0a.rrOpSI(expired_at, "YYYY-MM-dd'T'HH:mm:ss.SSS");
                if (strRrOpSI.equals("1") || strRrOpSI.equals("0")) {
                    context = viewInflate2.getContext();
                    i13 = Mp.HicDZW.referral_day;
                } else {
                    context = viewInflate2.getContext();
                    i13 = Mp.HicDZW.referral_days;
                }
                String string = context.getString(i13);
                Intrinsics.checkNotNull(string);
                ((TextView) viewInflate2.findViewById(Mp.W7Cnq5.tv_days_left_text_right)).setText(viewInflate2.getContext().getString(Mp.HicDZW.validity_referral_active) + " " + strRrOpSI + " " + string);
            }
            ImageView imageView2 = (ImageView) viewInflate2.findViewById(Mp.W7Cnq5.img_profile_pic);
            AppCompatTextView appCompatTextView = (AppCompatTextView) viewInflate2.findViewById(Mp.W7Cnq5.display_pic_initials);
            CardView cardView = (CardView) viewInflate2.findViewById(Mp.W7Cnq5.display_pic_card);
            Intrinsics.checkNotNull(cardView);
            Intrinsics.checkNotNull(appCompatTextView);
            ceTXybVl(sFMiYa, cardView, appCompatTextView);
            Intrinsics.checkNotNull(imageView2);
            n84TFkA9(imageView2, appCompatTextView, sFMiYa);
            Intrinsics.checkNotNull(viewInflate2);
            return viewInflate2;
        }
        if (view == null || !(view.getTag() instanceof RFQ3AA8)) {
            viewInflate = LayoutInflater.from(viewGroup != null ? viewGroup.getContext() : null).inflate(Mp.GU39Hcg.item_your_referrals_row_status, viewGroup, false);
        } else {
            viewInflate = view;
        }
        viewInflate.setTag(new RFQ3AA8());
        if (!this.rjljd6i) {
            viewInflate.setOnClickListener(null);
        }
        Object obj2 = this.ivfTYNl.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        SFMiYa sFMiYa2 = (SFMiYa) obj2;
        TextView textView4 = (TextView) viewInflate.findViewById(Mp.W7Cnq5.iyrrsName);
        String refereeName2 = sFMiYa2.getRefereeName();
        textView4.setText((refereeName2 == null || StringsKt.isBlank(refereeName2)) ? sFMiYa2.getRefereeMobileNo() : sFMiYa2.getRefereeName());
        CardView cardView2 = (CardView) viewInflate.findViewById(Mp.W7Cnq5.iyrrsProfileCircle);
        ImageView imageView3 = (ImageView) viewInflate.findViewById(Mp.W7Cnq5.iyrrsProfileImage);
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) viewInflate.findViewById(Mp.W7Cnq5.iyrrsPhotoInitials);
        Intrinsics.checkNotNull(cardView2);
        Intrinsics.checkNotNull(appCompatTextView2);
        ceTXybVl(sFMiYa2, cardView2, appCompatTextView2);
        Intrinsics.checkNotNull(imageView3);
        n84TFkA9(imageView3, appCompatTextView2, sFMiYa2);
        int i15 = Mp.W7Cnq5.iyrrsWinAmount;
        TextView textView5 = (TextView) viewInflate.findViewById(i15);
        final TextView textView6 = (TextView) viewInflate.findViewById(Mp.W7Cnq5.iyrrsDeeplinkWinAmount);
        TextView textView7 = (TextView) viewInflate.findViewById(Mp.W7Cnq5.iyrrsCtaText);
        int i16 = Mp.W7Cnq5.iyrrsDate;
        ViewGroup.LayoutParams layoutParams2 = ((TextView) viewInflate.findViewById(i16)).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).topMargin = 0;
        textView6.setVisibility(4);
        textView5.setVisibility(0);
        String referralReward2 = sFMiYa2.getReferralReward();
        if (referralReward2 == null || StringsKt.isBlank(referralReward2)) {
            ((TextView) viewInflate.findViewById(i15)).setVisibility(8);
        } else {
            textView5.setVisibility(0);
            textView5.setText(sFMiYa2.getReferralReward());
        }
        ((TextView) viewInflate.findViewById(i16)).setText(sFMiYa2.getFormattedDate());
        ((TextView) viewInflate.findViewById(Mp.W7Cnq5.iyrrsTagLine)).setText(sFMiYa2.getReferralInfoMsg());
        Context context2 = viewInflate.getContext();
        int i17 = Mp.LNd998w.color_00B8F5;
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context2, i17);
        if (sFMiYa2.getCta() == null && sFMiYa2.getCtaQuestion() == null) {
            textView7.setVisibility(8);
        } else {
            if (CommonUtility.eszJ2B0a.wZvYQ()) {
                textView7.setVisibility(8);
            } else {
                textView7.setVisibility(0);
            }
            sFMiYa2.getCtaUIString().setSpan(new N1vNRFSd(i10, iELbhX59K), sFMiYa2.getCtaStartPosition(), sFMiYa2.getCtaEndPosition(), 33);
            textView7.setText(sFMiYa2.getCtaUIString());
            textView7.setMovementMethod(LinkMovementMethod.getInstance());
        }
        String rewardDeeplink = sFMiYa2.getRewardDeeplink();
        if (rewardDeeplink != null && rewardDeeplink.length() != 0 && (referralReward = sFMiYa2.getReferralReward()) != null && referralReward.length() != 0) {
            textView6.setVisibility(0);
            textView5.setVisibility(4);
            String referralReward3 = sFMiYa2.getReferralReward();
            if (referralReward3 == null) {
                referralReward3 = "";
            }
            textView6.setText(referralReward3);
            textView6.setOnClickListener(new View.OnClickListener() { // from class: sm.Gyx10a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AXWzg4r.c1pvtY(this.njNibPNp, i10, view2);
                }
            });
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setStroke(3, fc6oya3h.RFQ3AA8.eLbhX59K(viewInflate.getContext(), i17));
            gradientDrawable.setCornerRadius(96.0f);
            textView6.setBackground(gradientDrawable);
            ViewGroup.LayoutParams layoutParams3 = ((TextView) viewInflate.findViewById(i16)).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams3)).topMargin = (int) (textView6.getContext().getResources().getDisplayMetrics().density * 14.0f);
        }
        String referralReward4 = sFMiYa2.getReferralReward();
        charSequenceAppend = referralReward4 != null ? referralReward4 : "";
        TextView textView8 = (TextView) viewInflate.findViewById(i16);
        if (StringsKt.contains(charSequenceAppend, (CharSequence) "Rewards Expired", true) || StringsKt.contains(charSequenceAppend, (CharSequence) "Reward Expired", true)) {
            i11 = 8;
            textView8.setVisibility(8);
            textView6.setVisibility(8);
            textView5.setVisibility(8);
        } else {
            i11 = 8;
        }
        if (StringsKt.contains(charSequenceAppend, (CharSequence) "Contact Support", true)) {
            textView5.setText(charSequenceAppend);
            textView5.setVisibility(0);
            textView6.setVisibility(i11);
            textView8.setVisibility(i11);
            Context context3 = viewInflate.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            myMyVU(context3);
        }
        if (StringsKt.contains(charSequenceAppend, (CharSequence) "Rewards in progress", true)) {
            textView6.setVisibility(i11);
            textView8.setVisibility(i11);
        }
        if (StringsKt.contains(charSequenceAppend, (CharSequence) "Scratch Card", true)) {
            textView5.setVisibility(4);
            textView6.setVisibility(0);
            textView6.setText(textView5.getContext().getString(Mp.HicDZW.referral_dashboard_claim_now));
            CommonUtility commonUtility = CommonUtility.eszJ2B0a;
            Intrinsics.checkNotNull(textView6);
            commonUtility.jwHWK(textView6);
            textView6.setTypeface(Typeface.create("sans-serif-medium", 0));
            textView6.setOnClickListener(new View.OnClickListener() { // from class: sm.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AXWzg4r.eImdmIyv(textView6, view2);
                }
            });
            i12 = 4;
            ((TextView) viewInflate.findViewById(i16)).setVisibility(4);
        } else {
            i12 = 4;
        }
        if (i10 == this.ivfTYNl.size() - 1) {
            viewInflate.findViewById(Mp.W7Cnq5.iyrrsReferralBottomLine).setVisibility(i12);
        } else {
            viewInflate.findViewById(Mp.W7Cnq5.iyrrsReferralBottomLine).setVisibility(0);
        }
        Intrinsics.checkNotNull(textView7);
        z3luKc(sFMiYa2, textView7, i10);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i10, int i11) {
        return true;
    }

    @Override // net.one97.paytm.referral.customcomponent.AnimatedExpandableListView.MY3jR
    public View ivfTYNl(int i10, int i11, boolean z10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(viewGroup != null ? viewGroup.getContext() : null).inflate(Mp.GU39Hcg.referral_dashboard_active_tab_payment_item_row, viewGroup, false);
        }
        Intrinsics.checkNotNull(view);
        Bv3FS bv3FS = ((SFMiYa) this.ivfTYNl.get(i10)).getCollectibleList().get(i11);
        Intrinsics.checkNotNullExpressionValue(bv3FS, "get(...)");
        Object obj = this.ivfTYNl.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return eTQUrp(view, bv3FS, (SFMiYa) obj, z10);
    }

    public final Triple mK94T(String str) throws IOException {
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "₹", false, 2, (Object) null)) {
            return new Triple(str, "", "");
        }
        String str2 = (String) StringsKt.split$default((CharSequence) str, new String[]{"₹"}, false, 0, 6, (Object) null).get(0);
        String str3 = (String) StringsKt.split$default((CharSequence) str, new String[]{"₹"}, false, 0, 6, (Object) null).get(1);
        StringBuilder sb2 = new StringBuilder();
        int length = str3.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str3.charAt(i10);
            if ('0' <= cCharAt && cCharAt < ':') {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        return new Triple(str2, "₹" + string, StringsKt.replace$default((String) StringsKt.split$default((CharSequence) str, new String[]{"₹"}, false, 0, 6, (Object) null).get(1), string, "", false, 4, (Object) null));
    }

    public final void myMyVU(Context context) {
        if (context instanceof ReferralDashboardLandingActivity) {
            ((ReferralDashboardLandingActivity) context).vuQglJb();
        }
    }

    public final void n84TFkA9(ImageView imageView, AppCompatTextView appCompatTextView, SFMiYa sFMiYa) {
        String refereeImgUrl = sFMiYa.getRefereeImgUrl();
        if (refereeImgUrl != null && refereeImgUrl.length() != 0) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), sFMiYa.getRefereeImgUrl(), null, 2, null).asrpyB(false).gbFHS2(null, new LNd998w(appCompatTextView, sFMiYa, imageView));
            return;
        }
        appCompatTextView.setVisibility(0);
        String refereeNameInitials = sFMiYa.getRefereeNameInitials();
        if (refereeNameInitials == null || StringsKt.isBlank(refereeNameInitials)) {
            imageView.setVisibility(0);
            appCompatTextView.setText("");
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(imageView.getContext(), XbU7b.ic_referral_referee_no_image));
        } else {
            imageView.setVisibility(4);
            imageView.setImageDrawable(null);
            appCompatTextView.setText(sFMiYa.getRefereeNameInitials());
        }
    }

    @Override // net.one97.paytm.referral.customcomponent.AnimatedExpandableListView.MY3jR
    public int osx7Pl0E(int i10) {
        ArrayList<Bv3FS> collectibleList = ((SFMiYa) this.ivfTYNl.get(i10)).getCollectibleList();
        if (collectibleList != null) {
            return collectibleList.size();
        }
        return 0;
    }

    public final void oyaOvpOs(ValueAnimator valueAnimator, Bv3FS bv3FS) {
        if (bv3FS.isAnimated()) {
            return;
        }
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        bv3FS.setInAnimated(true);
    }

    public final Function3 sMxPLer() {
        return this.osx7Pl0E;
    }

    public final void z3luKc(SFMiYa sFMiYa, TextView textView, final int i10) {
        if (StringsKt.equals(sFMiYa.getReferralStatus(), "FAILURE", true)) {
            String referralInfoMsg = sFMiYa.getReferralInfoMsg();
            if (referralInfoMsg == null || referralInfoMsg.length() == 0 || !StringsKt.equals(sFMiYa.getReferralInfoMsg(), "Your friend joined Paytm but didn't complete all payments in time", true)) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), Mp.LNd998w.color_00B8F5));
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) p497q7.SFMiYa.RETRY);
            spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
            textView.setText(spannableStringBuilder);
            textView.setOnClickListener(new View.OnClickListener() { // from class: sm.O5Z56VT6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AXWzg4r.egsKh(this.njNibPNp, i10, view);
                }
            });
        }
    }

    public static final void wtGiK9b(View view) {
    }
}
