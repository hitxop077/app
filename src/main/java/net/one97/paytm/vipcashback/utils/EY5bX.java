package net.one97.paytm.vipcashback.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.common.entity.vipcashback.UnscratchedProperties;
import net.one97.paytm.vipcashback.view.CustomScratchableRelativeLayout;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class EY5bX {
    public static boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static CountDownTimer ivfTYNl;
    public static int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.utils.EY5bX$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class CountDownTimerC2108MY3jR extends CountDownTimer {
            public final /* synthetic */ TextView aXYSYCVY;
            public final /* synthetic */ LinearLayout dUI84;
            public final /* synthetic */ TextView eLbhX59K;
            public final /* synthetic */ TextView eszJ2B0a;
            public final /* synthetic */ TextView ivfTYNl;
            public final /* synthetic */ LinearLayout oZ7qYn;
            public final /* synthetic */ TextView osx7Pl0E;
            public final /* synthetic */ Ref.LongRef rjljd6i;
            public final /* synthetic */ TextView zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CountDownTimerC2108MY3jR(TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LinearLayout linearLayout, LinearLayout linearLayout2, Ref.LongRef longRef, long j10) {
                super(j10, 1000L);
                this.eszJ2B0a = textView;
                this.aXYSYCVY = textView2;
                this.eLbhX59K = textView3;
                this.zDWsfFRp = textView4;
                this.ivfTYNl = textView5;
                this.osx7Pl0E = textView6;
                this.dUI84 = linearLayout;
                this.oZ7qYn = linearLayout2;
                this.rjljd6i = longRef;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                this.dUI84.setVisibility(8);
                TextView textView = this.osx7Pl0E;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                LinearLayout linearLayout = this.dUI84;
                linearLayout.announceForAccessibility(linearLayout.getContext().getString(Mp.HicDZW.accessibility_card_unlocked));
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j10) {
                CharSequence text;
                long j11 = j10 / ((long) 1000);
                long j12 = 60;
                long j13 = j11 / j12;
                long j14 = j13 / j12;
                long j15 = 24;
                long j16 = j14 / j15;
                TextView textView = this.eszJ2B0a;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                long j17 = j11 % j12;
                String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j17)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                TextView textView2 = this.aXYSYCVY;
                long j18 = j13 % j12;
                String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j18)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView2.setText(str2);
                TextView textView3 = this.eLbhX59K;
                long j19 = j14 % j15;
                String str3 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j19)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textView3.setText(str3);
                TextView textView4 = this.zDWsfFRp;
                String str4 = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j16)}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                textView4.setText(str4);
                if (((int) j16) == 1) {
                    this.ivfTYNl.setText(p497q7.SFMiYa.DAY);
                }
                TextView textView5 = this.osx7Pl0E;
                String string = (textView5 == null || (text = textView5.getText()) == null) ? null : text.toString();
                if (string == null) {
                    string = "";
                }
                String string2 = this.dUI84.getContext().getString(Mp.HicDZW.accessibility_timer_remaining, string, Long.valueOf(j16), Long.valueOf(j19), Long.valueOf(j18), Long.valueOf(j17), this.dUI84.getContext().getString(Mp.HicDZW.accessibility_essential_timer_note));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                LinearLayout linearLayout = this.oZ7qYn;
                if (linearLayout != null) {
                    linearLayout.setContentDescription(string2);
                }
                Ref.LongRef longRef = this.rjljd6i;
                if (j13 != longRef.element) {
                    longRef.element = j13;
                    LinearLayout linearLayout2 = this.oZ7qYn;
                    if (linearLayout2 != null) {
                        linearLayout2.announceForAccessibility(string2);
                    }
                }
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void oZ7qYn(Context context, ScratchCardData scratchCardData, View view) {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            ArrayList arrayList = new ArrayList();
            arrayList.add(scratchCardData.position);
            arrayList.add(scratchCardData.refrenceId);
            arrayList.add(scratchCardData.bannerId);
            Unit unit = Unit.INSTANCE;
            hicDZWELbhX59K.sendNewCustomGTMEventsWithMultipleLabel(context, "cashback_offers", "spin-banner-carousel-tapped", arrayList, null, "/cashback-landing", "cashback");
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K2 = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            String str = scratchCardData.redemptionCTADeeplink;
            if (str == null) {
                str = "";
            }
            hicDZWELbhX59K2.checkDeepLinking(context, str);
        }

        public final void aXYSYCVY() {
            Objects.toString(EY5bX.ivfTYNl);
            CountDownTimer countDownTimer = EY5bX.ivfTYNl;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:28:0x0169  */
        /* JADX WARN: Code duplicated, block: B:38:0x01f4  */
        public final View dUI84(final ScratchCardData scratchCardData, final Context mContext, boolean z10, boolean z11, Function1 function1) {
            net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g;
            View viewQLLw0g;
            CustomScratchableRelativeLayout customScratchableRelativeLayout;
            Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            if (!scratchCardData.isLockedCard) {
                if (!scratchCardData.isCustomType) {
                    try {
                        if (EY5bX.eLbhX59K && (qChIE25g = scratchCardData.progress) != null && (viewQLLw0g = qChIE25g.qLLw0g()) != null) {
                            if (viewQLLw0g.getParent() != null) {
                                ViewParent parent = viewQLLw0g.getParent();
                                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                ((ViewGroup) parent).removeView(viewQLLw0g);
                            }
                            View viewQLLw0g2 = qChIE25g.qLLw0g();
                            Intrinsics.checkNotNull(viewQLLw0g2);
                            return viewQLLw0g2;
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                    }
                    net.one97.paytm.vipcashback.fragment.QChIE25g qChIE25g2 = new net.one97.paytm.vipcashback.fragment.QChIE25g(mContext, scratchCardData, z10, z11, function1);
                    View viewUYRSwDm = qChIE25g2.uYRSwDm();
                    scratchCardData.progress = qChIE25g2;
                    return viewUYRSwDm;
                }
                View viewInflate = LayoutInflater.from(mContext).inflate(Mp.GU39Hcg.v2_scratch_card, (ViewGroup) null, false);
                int i10 = Mp.W7Cnq5.scratch_image;
                AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(i10);
                if (Build.VERSION.SDK_INT < 26) {
                    MY3jR mY3jR = EY5bX.eszJ2B0a;
                    if (mY3jR.zDWsfFRp()) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(mContext).aXYSYCVY(), scratchCardData.scratch_card_image, null, 2, null).pv6OM(mY3jR.osx7Pl0E(viewInflate.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.scrath_card_height)), mY3jR.osx7Pl0E(viewInflate.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.scrath_card_width))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), appCompatImageView, null, 2, null);
                    } else {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context = viewInflate.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView, null, 2, null);
                    }
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR3 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context2 = viewInflate.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context2).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView, null, 2, null);
                }
                ((AppCompatImageView) viewInflate.findViewById(i10)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.utils.ZKBAd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EY5bX.MY3jR.oZ7qYn(mContext, scratchCardData, view);
                    }
                });
                CustomScratchableRelativeLayout customScratchableRelativeLayout2 = (CustomScratchableRelativeLayout) viewInflate.findViewById(Mp.W7Cnq5.scratch_view);
                if (customScratchableRelativeLayout2 != null) {
                    customScratchableRelativeLayout2.setContentDescription(mContext.getString(Mp.HicDZW.accessibility_lucky_wheel));
                }
                if (!z11) {
                    Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                    Intrinsics.checkNotNull(viewInflate);
                    jg4Z0Io9.bsO5Vo(viewInflate);
                }
                if (customScratchableRelativeLayout2 != null) {
                    customScratchableRelativeLayout2.eLbhX59K();
                }
                Intrinsics.checkNotNull(viewInflate);
                return viewInflate;
            }
            View viewInflate2 = LayoutInflater.from(mContext).inflate(Mp.GU39Hcg.v2_scratch_card, (ViewGroup) null, false);
            if (!z11) {
                Jg4Z0Io9 jg4Z0Io10 = Jg4Z0Io9.eszJ2B0a;
                Intrinsics.checkNotNull(viewInflate2);
                jg4Z0Io10.bsO5Vo(viewInflate2);
            }
            if (Intrinsics.areEqual(scratchCardData.luckyDraw, Boolean.TRUE)) {
                if (viewInflate2 != null && (customScratchableRelativeLayout = (CustomScratchableRelativeLayout) viewInflate2.findViewById(Mp.W7Cnq5.scratch_view)) != null) {
                    customScratchableRelativeLayout.setContentDescription(mContext.getString(Mp.HicDZW.accessibility_lucky_draw_card));
                }
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewInflate2.findViewById(Mp.W7Cnq5.scratch_image);
                if (Build.VERSION.SDK_INT < 26) {
                    MY3jR mY3jR4 = EY5bX.eszJ2B0a;
                    if (mY3jR4.zDWsfFRp()) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR5 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context3 = viewInflate2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR5.eszJ2B0a(context3).aXYSYCVY(), scratchCardData.scratch_card_image, null, 2, null).pv6OM(mY3jR4.osx7Pl0E(viewInflate2.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.scrath_card_height)), mY3jR4.osx7Pl0E(viewInflate2.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.scrath_card_width))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), appCompatImageView2, null, 2, null);
                    } else {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR6 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context4 = viewInflate2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR6.eszJ2B0a(context4).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView2, null, 2, null);
                    }
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR7 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context5 = viewInflate2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR7.eszJ2B0a(context5).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView2, null, 2, null);
                }
                Intrinsics.checkNotNull(viewInflate2);
                qLLw0g(viewInflate2, scratchCardData);
                mTWLV(viewInflate2, scratchCardData);
                yxejkub(viewInflate2, scratchCardData);
            } else {
                ((AppCompatImageView) viewInflate2.findViewById(Mp.W7Cnq5.lock_card_icon)).setVisibility(8);
                ((AppCompatImageView) viewInflate2.findViewById(Mp.W7Cnq5.lock_card_background_image)).setVisibility(8);
                Intrinsics.checkNotNull(viewInflate2);
                yxejkub(viewInflate2, scratchCardData);
                CustomScratchableRelativeLayout customScratchableRelativeLayout3 = (CustomScratchableRelativeLayout) viewInflate2.findViewById(Mp.W7Cnq5.scratch_view);
                if (customScratchableRelativeLayout3 != null) {
                    customScratchableRelativeLayout3.setContentDescription(mContext.getString(Mp.HicDZW.accessibility_locked_card));
                }
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) viewInflate2.findViewById(Mp.W7Cnq5.scratch_image);
                if (Build.VERSION.SDK_INT < 26) {
                    MY3jR mY3jR8 = EY5bX.eszJ2B0a;
                    if (mY3jR8.zDWsfFRp()) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR9 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context6 = viewInflate2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR9.eszJ2B0a(context6).aXYSYCVY(), scratchCardData.scratch_card_image, null, 2, null).pv6OM(mY3jR8.osx7Pl0E(viewInflate2.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.scrath_card_height)), mY3jR8.osx7Pl0E(viewInflate2.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.scrath_card_width))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), appCompatImageView3, null, 2, null);
                    } else {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR10 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context7 = viewInflate2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR10.eszJ2B0a(context7).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView3, null, 2, null);
                    }
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR11 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context8 = viewInflate2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR11.eszJ2B0a(context8).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView3, null, 2, null);
                }
            }
            scratchCardData.lockedCardView = viewInflate2;
            return viewInflate2;
        }

        public final void eLbhX59K() {
            aXYSYCVY();
            EY5bX.ivfTYNl = null;
        }

        public final int ivfTYNl() {
            return EY5bX.zDWsfFRp;
        }

        public final void mTWLV(View originalView, ScratchCardData mCardInfo) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(originalView, "originalView");
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            View viewRjljd6i = rjljd6i(originalView, mCardInfo);
            AppCompatImageView appCompatImageView = (AppCompatImageView) viewRjljd6i.findViewById(Mp.W7Cnq5.lock_card_background_image);
            TextView textView = (TextView) viewRjljd6i.findViewById(Mp.W7Cnq5.lockCardTopText);
            String str3 = "";
            if (textView != null) {
                textView.setVisibility(0);
                UnscratchedProperties unscratchedProperties = mCardInfo.unscratchedProperties;
                if (unscratchedProperties == null || (str2 = unscratchedProperties.rewardTitle) == null) {
                    str2 = "";
                }
                textView.setText(str2);
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(viewRjljd6i.getContext(), Mp.LNd998w.white));
            }
            TextView textView2 = (TextView) viewRjljd6i.findViewById(Mp.W7Cnq5.lockCardTopSubText);
            if (textView2 != null) {
                textView2.setVisibility(0);
                UnscratchedProperties unscratchedProperties2 = mCardInfo.unscratchedProperties;
                if (unscratchedProperties2 != null && (str = unscratchedProperties2.rewardInfo) != null) {
                    str3 = str;
                }
                textView2.setText(str3);
                textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(viewRjljd6i.getContext(), Mp.LNd998w.white));
            }
            UnscratchedProperties unscratchedProperties3 = mCardInfo.unscratchedProperties;
            String str4 = unscratchedProperties3 != null ? unscratchedProperties3.rewardTitle : null;
            if (str4 == null || str4.length() == 0) {
                UnscratchedProperties unscratchedProperties4 = mCardInfo.unscratchedProperties;
                String str5 = unscratchedProperties4 != null ? unscratchedProperties4.rewardInfo : null;
                if (str5 == null || str5.length() == 0) {
                    appCompatImageView.setVisibility(8);
                    return;
                }
            }
            GradientDrawable gradientDrawableYiLiUsMh = CommonMethods.eszJ2B0a.yiLiUsMh("#BB9A3B", "#A17B13", GradientDrawable.Orientation.LEFT_RIGHT, 0, 20.0f, 0);
            if (gradientDrawableYiLiUsMh != null) {
                appCompatImageView.setBackground(gradientDrawableYiLiUsMh);
            }
            appCompatImageView.setVisibility(0);
        }

        public final int osx7Pl0E(int i10) {
            if (ivfTYNl() < 10) {
                uTIfLNK0(10);
            } else if (ivfTYNl() > 100) {
                uTIfLNK0(100);
            }
            return (i10 * ivfTYNl()) / 100;
        }

        public final void q1ORKN(Long l10, int i10, View view, ScratchCardData scratchCardData) {
            Resources resources;
            Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
            String string = null;
            View viewRjljd6i = view != null ? EY5bX.eszJ2B0a.rjljd6i(view, scratchCardData) : null;
            LinearLayout linearLayout = viewRjljd6i != null ? (LinearLayout) viewRjljd6i.findViewById(Mp.W7Cnq5.locked_timer) : null;
            TextView textView = viewRjljd6i != null ? (TextView) viewRjljd6i.findViewById(Mp.W7Cnq5.unlockingInText) : null;
            if (!scratchCardData.isLockedCard && !scratchCardData.isAssured && scratchCardData.showExpiryTimer && !scratchCardData.isCardScratched && viewRjljd6i != null) {
                EY5bX.eszJ2B0a.yxejkub(viewRjljd6i, scratchCardData);
                if (textView != null) {
                    textView.setAllCaps(true);
                    Context context = viewRjljd6i.getContext();
                    if (context != null && (resources = context.getResources()) != null) {
                        string = resources.getString(Mp.HicDZW.expiring_in_scratch_card);
                    }
                    textView.setText(string);
                    textView.setVisibility(0);
                }
            }
            if (linearLayout != null) {
                if (l10 == null) {
                    MY3jR mY3jR = EY5bX.eszJ2B0a;
                    linearLayout.setVisibility(8);
                } else {
                    long jLongValue = l10.longValue();
                    linearLayout.setVisibility(0);
                    EY5bX.eszJ2B0a.rJCQt16(linearLayout, jLongValue, textView);
                }
            }
        }

        public final void qLLw0g(View originalView, ScratchCardData mCardInfo) {
            String str;
            Intrinsics.checkNotNullParameter(originalView, "originalView");
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            View viewRjljd6i = rjljd6i(originalView, mCardInfo);
            AppCompatImageView appCompatImageView = (AppCompatImageView) viewRjljd6i.findViewById(Mp.W7Cnq5.lock_card_icon);
            appCompatImageView.setVisibility(0);
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = viewRjljd6i.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context);
            UnscratchedProperties unscratchedProperties = mCardInfo.unscratchedProperties;
            if (unscratchedProperties == null || (str = unscratchedProperties.rewardImageUrl) == null) {
                str = "";
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, str, null, 2, null), appCompatImageView, null, 2, null);
        }

        public final void rJCQt16(LinearLayout linearLayout, long j10, TextView textView) {
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(Mp.W7Cnq5.ticker_parent);
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = -1L;
            View viewFindViewById = linearLayout.findViewById(Mp.W7Cnq5.lc_days);
            Intrinsics.checkNotNull(viewFindViewById);
            LinearLayout linearLayout3 = (LinearLayout) viewFindViewById;
            int i10 = Mp.W7Cnq5.tv_header;
            View viewFindViewById2 = linearLayout3.findViewById(i10);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2;
            int i11 = Mp.W7Cnq5.tv_footer;
            View viewFindViewById3 = linearLayout3.findViewById(i11);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            TextView textView3 = (TextView) viewFindViewById3;
            LinearLayout linearLayout4 = (LinearLayout) linearLayout.findViewById(Mp.W7Cnq5.lc_hours);
            View viewFindViewById4 = linearLayout4.findViewById(i10);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            View viewFindViewById5 = linearLayout4.findViewById(i11);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            LinearLayout linearLayout5 = (LinearLayout) linearLayout.findViewById(Mp.W7Cnq5.lc_minutes);
            View viewFindViewById6 = linearLayout5.findViewById(i10);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            View viewFindViewById7 = linearLayout5.findViewById(i11);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            LinearLayout linearLayout6 = (LinearLayout) linearLayout.findViewById(Mp.W7Cnq5.lc_seconds);
            View viewFindViewById8 = linearLayout6.findViewById(i10);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            TextView textView4 = (TextView) viewFindViewById8;
            View viewFindViewById9 = linearLayout6.findViewById(i11);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            ((TextView) viewFindViewById9).setText("SEC");
            ((TextView) viewFindViewById7).setText("MIN");
            ((TextView) viewFindViewById5).setText(SFConstants.TIME_UNIT_HRS);
            textView3.setText(SFConstants.TIME_UNIT_DAYS);
            CountDownTimerC2108MY3jR countDownTimerC2108MY3jR = new CountDownTimerC2108MY3jR(textView4, (TextView) viewFindViewById6, (TextView) viewFindViewById4, textView2, textView3, textView, linearLayout, linearLayout2, longRef, j10 - p497q7.ZQB7k.eszJ2B0a.ivfTYNl());
            CountDownTimer countDownTimer = EY5bX.ivfTYNl;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            EY5bX.ivfTYNl = countDownTimerC2108MY3jR;
            countDownTimerC2108MY3jR.cancel();
            countDownTimerC2108MY3jR.start();
        }

        public final View rjljd6i(View view, ScratchCardData scratchCardData) {
            if (scratchCardData.isLockedCard || scratchCardData.isAssured || !scratchCardData.showExpiryTimer || scratchCardData.isCardScratched) {
                return view;
            }
            View viewFindViewById = view.findViewById(Mp.W7Cnq5.scTimerContainer);
            viewFindViewById.setVisibility(0);
            ((AppCompatImageView) viewFindViewById.findViewById(Mp.W7Cnq5.scratch_image)).setVisibility(8);
            return viewFindViewById;
        }

        public final void uTIfLNK0(int i10) {
            EY5bX.zDWsfFRp = i10;
        }

        public final void uYRSwDm(LinearLayout linearLayout, TextView textView) {
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Context context = linearLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout.setBackground(companion.oqgjooY(context, Mp.LNd998w.color_FED533, 20.0f, 20.0f));
            linearLayout.setVisibility(0);
            textView.setVisibility(0);
            q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = new q2br1ibc.SFMiYa().bsO5Vo().rJCQt16(0, linearLayout.getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_4dp)).uTIfLNK0();
            Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK0, "build(...)");
            q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW(sFMiYaUTIfLNK0);
            hicDZW.oqgjooY(fc6oya3h.RFQ3AA8.zDWsfFRp(textView.getContext(), Mp.LNd998w.color_3C2F08));
            androidx.core.view.B7egvu.ax4dV(textView, hicDZW);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005c  */
        public final void yxejkub(View originalView, ScratchCardData scratchCardData) {
            Intrinsics.checkNotNullParameter(originalView, "originalView");
            Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
            View viewRjljd6i = rjljd6i(originalView, scratchCardData);
            View element = viewRjljd6i.findViewById(Mp.W7Cnq5.locked_timer);
            TextView textView = (TextView) viewRjljd6i.findViewById(Mp.W7Cnq5.unlockingInText);
            LinearLayout linearLayout = (LinearLayout) element;
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Context context = viewRjljd6i.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linearLayout.setBackground(companion.oqgjooY(context, Mp.LNd998w.color_FED533, 20.0f, 20.0f));
            UnscratchedProperties unscratchedProperties = scratchCardData.unscratchedProperties;
            String str = unscratchedProperties != null ? unscratchedProperties.rewardTitle : null;
            if (str == null || str.length() == 0) {
                zPJpxWz(linearLayout, 25.0f);
            } else {
                UnscratchedProperties unscratchedProperties2 = scratchCardData.unscratchedProperties;
                String str2 = unscratchedProperties2 != null ? unscratchedProperties2.rewardInfo : null;
                if (str2 == null || str2.length() == 0) {
                    zPJpxWz(linearLayout, 25.0f);
                } else {
                    zPJpxWz(linearLayout, 12.0f);
                }
            }
            String str3 = scratchCardData.description;
            if (str3 == null) {
                linearLayout.setVisibility(8);
                textView.setVisibility(8);
                if (scratchCardData.showExpiryTimer) {
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    Intrinsics.checkNotNull(textView);
                    uYRSwDm(linearLayout, textView);
                    return;
                }
                return;
            }
            if (str3.length() == 0) {
                linearLayout.setVisibility(8);
                textView.setVisibility(8);
            } else {
                MY3jR mY3jR = EY5bX.eszJ2B0a;
                Intrinsics.checkNotNullExpressionValue(element, "element");
                Intrinsics.checkNotNull(textView);
                mY3jR.uYRSwDm(linearLayout, textView);
            }
        }

        public final boolean zDWsfFRp() {
            return EY5bX.aXYSYCVY;
        }

        public final void zPJpxWz(LinearLayout linearLayout, float f10) {
            ViewGroup.LayoutParams layoutParams;
            if (linearLayout == null || (layoutParams = linearLayout.getLayoutParams()) == null) {
                return;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = jg4Z0Io9.zDWsfFRp(66.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = jg4Z0Io9.zPJpxWz(262.0f);
            float fEImdmIyv = jg4Z0Io9.eImdmIyv(jg4Z0Io9.zPJpxWz(10.0f));
            float f11 = 0;
            androidx.compose.foundation.layout.Db8eU7XV.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv), fxz8mb.GU39Hcg.qLLw0g(f11));
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = jg4Z0Io9.zDWsfFRp(f10);
        }

        public MY3jR() {
        }
    }

    static {
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        aXYSYCVY = n1vNRFSd.eImdmIyv();
        eLbhX59K = n1vNRFSd.iH2Sq1o7("cb_memory_opt", true);
        zDWsfFRp = n1vNRFSd.mK94T();
    }
}
