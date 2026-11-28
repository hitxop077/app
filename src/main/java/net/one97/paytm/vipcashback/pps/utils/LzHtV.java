package net.one97.paytm.vipcashback.pps.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.card.MaterialCardView;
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
import net.one97.paytm.vipcashback.pps.activity.V4ScratchCardCarouselActivity;
import net.one97.paytm.vipcashback.pps.view.PPSCustomScratchableRelativeLayout;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class LzHtV {
    public static boolean aXYSYCVY;
    public static int eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static CountDownTimer zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.pps.utils.LzHtV$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class CountDownTimerC2105MY3jR extends CountDownTimer {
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
            public CountDownTimerC2105MY3jR(TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LinearLayout linearLayout, LinearLayout linearLayout2, Ref.LongRef longRef, long j10) {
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

        public static /* synthetic */ void zPJpxWz(MY3jR mY3jR, Long l10, int i10, View view, ScratchCardData scratchCardData, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                scratchCardData = null;
            }
            mY3jR.rjljd6i(l10, i10, view, scratchCardData);
        }

        public final void aXYSYCVY() {
            Objects.toString(LzHtV.zDWsfFRp);
            CountDownTimer countDownTimer = LzHtV.zDWsfFRp;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:34:0x0162  */
        /* JADX WARN: Code duplicated, block: B:53:0x021f  */
        public final View dUI84(final ScratchCardData scratchCardData, final Context mContext, boolean z10, boolean z11, Function1 function1) {
            View viewFindViewById;
            LinearLayout linearLayout;
            PPSCustomScratchableRelativeLayout pPSCustomScratchableRelativeLayout;
            View viewFindViewById2;
            LinearLayout linearLayout2;
            Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            if (!scratchCardData.isLockedCard) {
                if (!scratchCardData.isCustomType) {
                    return new KpPYc30(mContext, scratchCardData, z10, z11, function1).uTIfLNK0();
                }
                View viewInflate = LayoutInflater.from(mContext).inflate(Mp.GU39Hcg.v4_scratch_card, (ViewGroup) null, false);
                if (viewInflate != null && (linearLayout = (LinearLayout) viewInflate.findViewById(Mp.W7Cnq5.v4_locked_timer)) != null) {
                    linearLayout.setVisibility(8);
                }
                if (viewInflate != null && (viewFindViewById = viewInflate.findViewById(Mp.W7Cnq5.handAnimation)) != null) {
                    viewFindViewById.setVisibility(8);
                }
                ((MaterialCardView) viewInflate.findViewById(Mp.W7Cnq5.cardview_scratch_card_after_rootview)).setVisibility(0);
                int i10 = Mp.W7Cnq5.v4scratch_image;
                AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(i10);
                if (Build.VERSION.SDK_INT < 26) {
                    MY3jR mY3jR = LzHtV.eszJ2B0a;
                    if (mY3jR.zDWsfFRp()) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(mContext).aXYSYCVY(), scratchCardData.scratch_card_image, null, 2, null).pv6OM(mY3jR.osx7Pl0E(viewInflate.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.v4_sc_height)), mY3jR.osx7Pl0E(viewInflate.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.v4_sc_width))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), appCompatImageView, null, 2, null);
                    } else {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context = viewInflate.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView, null, 2, null);
                    }
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR3 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context2 = viewInflate.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context2).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView, null, 2, null);
                }
                ((AppCompatImageView) viewInflate.findViewById(i10)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.pps.utils.HUwff
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LzHtV.MY3jR.oZ7qYn(mContext, scratchCardData, view);
                    }
                });
                PPSCustomScratchableRelativeLayout pPSCustomScratchableRelativeLayout2 = (PPSCustomScratchableRelativeLayout) viewInflate.findViewById(Mp.W7Cnq5.v4scratch_view);
                if (pPSCustomScratchableRelativeLayout2 != null) {
                    pPSCustomScratchableRelativeLayout2.setContentDescription(mContext.getString(Mp.HicDZW.accessibility_lucky_wheel));
                    pPSCustomScratchableRelativeLayout2.eLbhX59K();
                }
                Intrinsics.checkNotNull(viewInflate);
                return viewInflate;
            }
            View viewInflate2 = LayoutInflater.from(mContext).inflate(Mp.GU39Hcg.v4_scratch_card, (ViewGroup) null, false);
            if (viewInflate2 != null && (linearLayout2 = (LinearLayout) viewInflate2.findViewById(Mp.W7Cnq5.v4_locked_timer)) != null) {
                linearLayout2.setVisibility(0);
            }
            if (viewInflate2 != null && (viewFindViewById2 = viewInflate2.findViewById(Mp.W7Cnq5.handAnimation)) != null) {
                viewFindViewById2.setVisibility(8);
            }
            if (Intrinsics.areEqual(scratchCardData.luckyDraw, Boolean.TRUE)) {
                if (viewInflate2 != null && (pPSCustomScratchableRelativeLayout = (PPSCustomScratchableRelativeLayout) viewInflate2.findViewById(Mp.W7Cnq5.v4scratch_view)) != null) {
                    pPSCustomScratchableRelativeLayout.setContentDescription(mContext.getString(Mp.HicDZW.accessibility_lucky_draw_card));
                }
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewInflate2.findViewById(Mp.W7Cnq5.v4scratch_image);
                if (Build.VERSION.SDK_INT < 26) {
                    MY3jR mY3jR4 = LzHtV.eszJ2B0a;
                    if (mY3jR4.zDWsfFRp()) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR5 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context3 = viewInflate2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR5.eszJ2B0a(context3).aXYSYCVY(), scratchCardData.scratch_card_image, null, 2, null).pv6OM(mY3jR4.osx7Pl0E(viewInflate2.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.v4_sc_height)), mY3jR4.osx7Pl0E(viewInflate2.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.v4_sc_width))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), appCompatImageView2, null, 2, null);
                    } else {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR6 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context4 = viewInflate2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR6.eszJ2B0a(context4).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView2, null, 2, null);
                    }
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR7 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context5 = viewInflate2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR7.eszJ2B0a(context5).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView2, null, 2, null);
                }
                Intrinsics.checkNotNull(viewInflate2);
                q1ORKN(viewInflate2, scratchCardData);
                uTIfLNK0(viewInflate2, scratchCardData);
            } else {
                Intrinsics.checkNotNull(viewInflate2);
                uTIfLNK0(viewInflate2, scratchCardData);
                PPSCustomScratchableRelativeLayout pPSCustomScratchableRelativeLayout3 = (PPSCustomScratchableRelativeLayout) viewInflate2.findViewById(Mp.W7Cnq5.v4scratch_view);
                if (pPSCustomScratchableRelativeLayout3 != null) {
                    pPSCustomScratchableRelativeLayout3.setContentDescription(mContext.getString(Mp.HicDZW.accessibility_locked_card));
                }
                AppCompatImageView appCompatImageView3 = (AppCompatImageView) viewInflate2.findViewById(Mp.W7Cnq5.v4scratch_image);
                if (Build.VERSION.SDK_INT < 26) {
                    MY3jR mY3jR8 = LzHtV.eszJ2B0a;
                    if (mY3jR8.zDWsfFRp()) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR9 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context6 = viewInflate2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR9.eszJ2B0a(context6).aXYSYCVY(), scratchCardData.scratch_card_image, null, 2, null).pv6OM(mY3jR8.osx7Pl0E(viewInflate2.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.v4_sc_height)), mY3jR8.osx7Pl0E(viewInflate2.getContext().getResources().getDimensionPixelOffset(Mp.N1vNRFSd.v4_sc_width))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), appCompatImageView3, null, 2, null);
                    } else {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR10 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                        Context context7 = viewInflate2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR10.eszJ2B0a(context7).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView3, null, 2, null);
                    }
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR11 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context8 = viewInflate2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR11.eszJ2B0a(context8).aB0u11(Integer.valueOf(Mp.XbU7b.sc_revamp_placeholder)), scratchCardData.scratch_card_image, null, 2, null), appCompatImageView3, null, 2, null);
                }
            }
            ((MaterialCardView) viewInflate2.findViewById(Mp.W7Cnq5.cardview_scratch_card_after_rootview)).setVisibility(0);
            scratchCardData.lockedCardView = viewInflate2;
            return viewInflate2;
        }

        public final void eLbhX59K() {
            aXYSYCVY();
            LzHtV.zDWsfFRp = null;
        }

        public final int ivfTYNl() {
            return LzHtV.eLbhX59K;
        }

        public final int osx7Pl0E(int i10) {
            if (ivfTYNl() < 10) {
                qLLw0g(10);
            } else if (ivfTYNl() > 100) {
                qLLw0g(100);
            }
            return (i10 * ivfTYNl()) / 100;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0063  */
        public final void q1ORKN(View view, ScratchCardData mCardInfo) {
            int i10;
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
            UnscratchedProperties unscratchedProperties = mCardInfo.unscratchedProperties;
            if (unscratchedProperties != null && (str2 = unscratchedProperties.rewardImageUrl) != null) {
                AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(Mp.W7Cnq5.v4LuckyDrawRewardImage);
                appCompatImageView.setVisibility(0);
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).sgCXktTD(B7.JQAVH.HIGH), str2, null, 2, null), appCompatImageView, null, 2, null);
            }
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(Mp.W7Cnq5.v4LuckyDrawImage);
            UnscratchedProperties unscratchedProperties2 = mCardInfo.unscratchedProperties;
            String str3 = unscratchedProperties2 != null ? unscratchedProperties2.rewardImageUrl : null;
            if (str3 == null || str3.length() == 0) {
                UnscratchedProperties unscratchedProperties3 = mCardInfo.unscratchedProperties;
                String str4 = unscratchedProperties3 != null ? unscratchedProperties3.rewardInfo : null;
                if (str4 == null || str4.length() == 0) {
                    i10 = 8;
                } else {
                    i10 = 0;
                }
            } else {
                i10 = 0;
            }
            appCompatImageView2.setVisibility(i10);
            appCompatImageView2.setImageResource(Mp.XbU7b.luckydraw);
            TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.v4LuckyDrawRewardDescription);
            textView.setVisibility(0);
            UnscratchedProperties unscratchedProperties4 = mCardInfo.unscratchedProperties;
            if (unscratchedProperties4 == null || (str = unscratchedProperties4.rewardInfo) == null) {
                str = "";
            }
            textView.setText(str);
        }

        public final void qLLw0g(int i10) {
            LzHtV.eLbhX59K = i10;
        }

        public final void rjljd6i(Long l10, int i10, View view, ScratchCardData scratchCardData) {
            Resources resources;
            String string = null;
            if ((view != null ? view.getContext() : null) instanceof V4ScratchCardCarouselActivity) {
                LinearLayout linearLayout = view != null ? (LinearLayout) view.findViewById(Mp.W7Cnq5.v4_locked_timer) : null;
                TextView textView = view != null ? (TextView) view.findViewById(Mp.W7Cnq5.v4_unlocking_text) : null;
                if (scratchCardData != null && !scratchCardData.isLockedCard && !scratchCardData.isAssured && scratchCardData.showExpiryTimer && !scratchCardData.isCardScratched && textView != null) {
                    textView.setAllCaps(true);
                    Context context = textView.getContext();
                    if (context != null && (resources = context.getResources()) != null) {
                        string = resources.getString(Mp.HicDZW.expiring_in_scratch_card);
                    }
                    textView.setText(string);
                    textView.setVisibility(0);
                }
                if (linearLayout != null) {
                    if (l10 == null) {
                        MY3jR mY3jR = LzHtV.eszJ2B0a;
                        linearLayout.setVisibility(8);
                    } else {
                        long jLongValue = l10.longValue();
                        linearLayout.setVisibility(0);
                        LzHtV.eszJ2B0a.yxejkub(linearLayout, jLongValue);
                    }
                }
            }
        }

        public final void uTIfLNK0(View view, ScratchCardData scratchCardData) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
            TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.v4_unlocking_text);
            String str = scratchCardData.description;
            if (str == null || str.length() == 0) {
                textView.setVisibility(8);
            } else {
                textView.setText(textView.getContext().getString(Mp.HicDZW.v3_cashback_unlocking_in));
                textView.setVisibility(0);
            }
        }

        public final void uYRSwDm(View view, ScratchCardData scratchCardData) {
            Resources resources;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(scratchCardData, "scratchCardData");
            if (scratchCardData.isLockedCard || scratchCardData.isAssured || !scratchCardData.showExpiryTimer || scratchCardData.isCardScratched) {
                return;
            }
            LinearLayout linearLayout = (LinearLayout) view.findViewById(Mp.W7Cnq5.v4_locked_timer);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            TextView textView = (TextView) view.findViewById(Mp.W7Cnq5.v4_unlocking_text);
            if (textView != null) {
                textView.setAllCaps(true);
                Context context = textView.getContext();
                textView.setText((context == null || (resources = context.getResources()) == null) ? null : resources.getString(Mp.HicDZW.expiring_in_scratch_card));
                textView.setVisibility(0);
            }
        }

        public final void yxejkub(LinearLayout linearLayout, long j10) {
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(Mp.W7Cnq5.ticker_parent);
            TextView textView = (TextView) linearLayout.findViewById(Mp.W7Cnq5.v4_unlocking_text);
            Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = -1L;
            View viewFindViewById = linearLayout.findViewById(Mp.W7Cnq5.v4_lc_days);
            Intrinsics.checkNotNull(viewFindViewById);
            LinearLayout linearLayout3 = (LinearLayout) viewFindViewById;
            int i10 = Mp.W7Cnq5.v4_tv_header;
            View viewFindViewById2 = linearLayout3.findViewById(i10);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2;
            int i11 = Mp.W7Cnq5.v4_tv_footer;
            View viewFindViewById3 = linearLayout3.findViewById(i11);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            TextView textView3 = (TextView) viewFindViewById3;
            LinearLayout linearLayout4 = (LinearLayout) linearLayout.findViewById(Mp.W7Cnq5.v4_lc_hours);
            View viewFindViewById4 = linearLayout4.findViewById(i10);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            View viewFindViewById5 = linearLayout4.findViewById(i11);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            LinearLayout linearLayout5 = (LinearLayout) linearLayout.findViewById(Mp.W7Cnq5.v4_lc_minutes);
            View viewFindViewById6 = linearLayout5.findViewById(i10);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            View viewFindViewById7 = linearLayout5.findViewById(i11);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            LinearLayout linearLayout6 = (LinearLayout) linearLayout.findViewById(Mp.W7Cnq5.v4_lc_seconds);
            View viewFindViewById8 = linearLayout6.findViewById(i10);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            TextView textView4 = (TextView) viewFindViewById8;
            View viewFindViewById9 = linearLayout6.findViewById(i11);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            ((TextView) viewFindViewById9).setText("SEC");
            ((TextView) viewFindViewById7).setText("MIN");
            ((TextView) viewFindViewById5).setText(SFConstants.TIME_UNIT_HRS);
            textView3.setText(SFConstants.TIME_UNIT_DAYS);
            CountDownTimerC2105MY3jR countDownTimerC2105MY3jR = new CountDownTimerC2105MY3jR(textView4, (TextView) viewFindViewById6, (TextView) viewFindViewById4, textView2, textView3, textView, linearLayout, linearLayout2, longRef, j10 - p497q7.ZQB7k.eszJ2B0a.ivfTYNl());
            CountDownTimer countDownTimer = LzHtV.zDWsfFRp;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            LzHtV.zDWsfFRp = countDownTimerC2105MY3jR;
            countDownTimerC2105MY3jR.cancel();
            countDownTimerC2105MY3jR.start();
        }

        public final boolean zDWsfFRp() {
            return LzHtV.aXYSYCVY;
        }

        public MY3jR() {
        }
    }

    static {
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        aXYSYCVY = n1vNRFSd.eImdmIyv();
        eLbhX59K = n1vNRFSd.mK94T();
    }
}
