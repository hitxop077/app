package net.one97.paytm.vipcashback.fragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.ScratchCardData;
import net.one97.paytm.v2.features.scratchcard.v2.V2ScratchCardCarouselActivity;
import net.one97.paytm.vipcashback.view.CustomScratchableRelativeLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class QChIE25g implements L1.XbU7b.RFQ3AA8 {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public final ScratchCardData aXYSYCVY;
    public L1.XbU7b dUI84;
    public final boolean eLbhX59K;
    public final Context eszJ2B0a;
    public final Function1 ivfTYNl;
    public View osx7Pl0E;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ Ref.ObjectRef aXYSYCVY;

        public RFQ3AA8(Ref.ObjectRef objectRef) {
            this.aXYSYCVY = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            if (QChIE25g.this.mTWLV()) {
                ImageView imageView = (ImageView) this.aXYSYCVY.element;
                Intrinsics.checkNotNull(bitmap);
                imageView.setImageBitmap(bitmap);
            } else {
                QChIE25g.this.oZ7qYn();
            }
            Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Context contextUTIfLNK0 = QChIE25g.this.uTIfLNK0();
            View view = QChIE25g.this.osx7Pl0E;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view = null;
            }
            mY3jR.bzHsCEa(contextUTIfLNK0, view, QChIE25g.this.q1ORKN(), null);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            String str = QChIE25g.this.q1ORKN().scratch_card_image;
        }
    }

    public QChIE25g(Context mContext, ScratchCardData mCardInfo, boolean z10, boolean z11, Function1 function1) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mCardInfo, "mCardInfo");
        this.eszJ2B0a = mContext;
        this.aXYSYCVY = mCardInfo;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
        this.ivfTYNl = function1;
    }

    public static final void jAM6dcNA(L1.XbU7b xbU7b) {
        if (xbU7b != null) {
            xbU7b.oyaOvpOs();
        }
    }

    public static final void rjljd6i(final QChIE25g qChIE25g) {
        View view = qChIE25g.osx7Pl0E;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.isccRoot);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
        Tp.N1vNRFSd n1vNRFSd = Tp.N1vNRFSd.eszJ2B0a;
        float fBYzRfh = n1vNRFSd.bYzRfh() != 0 ? n1vNRFSd.bYzRfh() / 100 : 0.0f;
        int i10 = Mp.W7Cnq5.scratch_view;
        L1.XbU7b xbU7bZ3luKc = L1.XbU7b.uTIfLNK0(constraintLayout, i10).egsKh(fBYzRfh).ceTXybVl(qChIE25g.eszJ2B0a, 30).wtGiK9b(true).jdF33N(true).z3luKc(qChIE25g);
        View view3 = qChIE25g.osx7Pl0E;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view3 = null;
        }
        xbU7bZ3luKc.gA0EO(view3.findViewById(Mp.W7Cnq5.scratch_card_after_rootview));
        xbU7bZ3luKc.dUI84();
        qChIE25g.dUI84 = xbU7bZ3luKc;
        View view4 = qChIE25g.osx7Pl0E;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
        } else {
            view2 = view4;
        }
        CustomScratchableRelativeLayout customScratchableRelativeLayout = (CustomScratchableRelativeLayout) view2.findViewById(i10);
        if (customScratchableRelativeLayout != null) {
            net.one97.paytm.vipcashback.utils.IMpOqqn iMpOqqn = net.one97.paytm.vipcashback.utils.IMpOqqn.eszJ2B0a;
            String string = qChIE25g.eszJ2B0a.getString(Mp.HicDZW.accessibility_reveal_scratch_card);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iMpOqqn.eLbhX59K(customScratchableRelativeLayout, string, new Function0() { // from class: net.one97.paytm.vipcashback.fragment.I1KGSb0S
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QChIE25g.zPJpxWz(this.njNibPNp);
                }
            });
        }
    }

    public static final boolean yxejkub(View v10, MotionEvent m10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(m10, "m");
        return true;
    }

    public static final Unit zPJpxWz(QChIE25g qChIE25g) {
        qChIE25g.rtsRj();
        return Unit.INSTANCE;
    }

    @Override // L1.XbU7b.RFQ3AA8
    public void aXYSYCVY(L1.XbU7b xbU7b) {
        rJCQt16(xbU7b);
    }

    public final boolean mTWLV() {
        return this.zDWsfFRp;
    }

    public final void oZ7qYn() {
        new Handler().post(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.RNKsLmd
            @Override // java.lang.Runnable
            public final void run() {
                QChIE25g.rjljd6i(this.njNibPNp);
            }
        });
    }

    public final ScratchCardData q1ORKN() {
        return this.aXYSYCVY;
    }

    public final View qLLw0g() {
        View view = this.osx7Pl0E;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final void rJCQt16(final L1.XbU7b xbU7b) {
        ScratchCardData scratchCardData = this.aXYSYCVY;
        if (scratchCardData.isCardScratched) {
            return;
        }
        scratchCardData.isCardScratched = true;
        Function1 function1 = this.ivfTYNl;
        if (function1 != null) {
            function1.invoke(scratchCardData);
        }
        if (xbU7b != null) {
            xbU7b.oZ7qYn();
        }
        View view = this.osx7Pl0E;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view = null;
        }
        ((ConstraintLayout) view.findViewById(Mp.W7Cnq5.scratch_card_before_rootview)).setEnabled(true);
        ScratchCardData scratchCardData2 = this.aXYSYCVY;
        if (!scratchCardData2.isLockedCard && !scratchCardData2.isAssured && scratchCardData2.showExpiryTimer) {
            View view3 = this.osx7Pl0E;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
            } else {
                view2 = view3;
            }
            ((ConstraintLayout) view2.findViewById(Mp.W7Cnq5.scTimerContainer)).setVisibility(8);
        }
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.fragment.UjGBKKw
            @Override // java.lang.Runnable
            public final void run() {
                QChIE25g.jAM6dcNA(xbU7b);
            }
        }, 100L);
    }

    public final void rtsRj() {
        rJCQt16(this.dUI84);
        View view = this.osx7Pl0E;
        if (view != null) {
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view = null;
            }
            view.announceForAccessibility(this.eszJ2B0a.getString(Mp.HicDZW.accessibility_scratch_card_revealed));
        }
    }

    public final Context uTIfLNK0() {
        return this.eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0243  */
    /* JADX WARN: Code duplicated, block: B:120:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, android.view.View, java.lang.Object] */
    public final View uYRSwDm() {
        View view;
        String str;
        View view2;
        String str2;
        View viewInflate = LayoutInflater.from(this.eszJ2B0a).inflate(Mp.GU39Hcg.v2_scratch_card, (ViewGroup) null, false);
        this.osx7Pl0E = viewInflate;
        net.one97.paytm.vipcashback.utils.Jg4Z0Io9 jg4Z0Io9 = net.one97.paytm.vipcashback.utils.Jg4Z0Io9.eszJ2B0a;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            viewInflate = null;
        }
        jg4Z0Io9.bsO5Vo(viewInflate);
        if (!this.eLbhX59K) {
            View view3 = this.osx7Pl0E;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view3 = null;
            }
            int i10 = Mp.W7Cnq5.dummy_view;
            View viewFindViewById = view3.findViewById(i10);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            View view4 = this.osx7Pl0E;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view4 = null;
            }
            View viewFindViewById2 = view4.findViewById(i10);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnTouchListener(new View.OnTouchListener() { // from class: net.one97.paytm.vipcashback.fragment.AfGFIA
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view5, MotionEvent motionEvent) {
                        return QChIE25g.yxejkub(view5, motionEvent);
                    }
                });
            }
        }
        View view5 = this.osx7Pl0E;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            view5 = null;
        }
        CustomScratchableRelativeLayout customScratchableRelativeLayout = (CustomScratchableRelativeLayout) view5.findViewById(Mp.W7Cnq5.scratch_view);
        ScratchCardData scratchCardData = this.aXYSYCVY;
        String str3 = "";
        if (scratchCardData.isScratchCard) {
            boolean z10 = scratchCardData.isCardScratched;
            if (z10 && !scratchCardData.isCardViewed) {
                customScratchableRelativeLayout.setVisibility(8);
                View view6 = this.osx7Pl0E;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                    view6 = null;
                }
                ((ConstraintLayout) view6.findViewById(Mp.W7Cnq5.scratch_card_before_rootview)).setEnabled(true);
                Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
                Context context = this.eszJ2B0a;
                View view7 = this.osx7Pl0E;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                    view7 = null;
                }
                mY3jR.bzHsCEa(context, view7, this.aXYSYCVY, null);
            } else if (z10 && scratchCardData.isCardViewed) {
                customScratchableRelativeLayout.setVisibility(8);
                View view8 = this.osx7Pl0E;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                    view8 = null;
                }
                ConstraintLayout constraintLayout = (ConstraintLayout) view8.findViewById(Mp.W7Cnq5.scratch_card_before_rootview);
                constraintLayout.setEnabled(true);
                constraintLayout.setVisibility(8);
                if (this.eszJ2B0a instanceof V2ScratchCardCarouselActivity) {
                    String strIvfTYNl = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.ivfTYNl();
                    ScratchCardData scratchCardData2 = this.aXYSYCVY;
                    if (scratchCardData2 != null && (str2 = scratchCardData2.originalRedeemptionType) != null) {
                        str3 = str2;
                    }
                    if (StringsKt.equals(strIvfTYNl, str3, true)) {
                        Db8eU7XV.MY3jR mY3jR2 = Db8eU7XV.eszJ2B0a;
                        Context context2 = this.eszJ2B0a;
                        View view9 = this.osx7Pl0E;
                        if (view9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mView");
                            view9 = null;
                        }
                        ScratchCardData scratchCardData3 = this.aXYSYCVY;
                        Context context3 = this.eszJ2B0a;
                        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type net.one97.paytm.v2.features.scratchcard.v2.V2ScratchCardCarouselActivity");
                        mY3jR2.bzHsCEa(context2, view9, scratchCardData3, ((V2ScratchCardCarouselActivity) context3).getHeaderItemCallbackListener());
                    } else {
                        Db8eU7XV.MY3jR mY3jR3 = Db8eU7XV.eszJ2B0a;
                        Context context4 = this.eszJ2B0a;
                        view2 = this.osx7Pl0E;
                        if (view2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mView");
                            view2 = null;
                        }
                        mY3jR3.bzHsCEa(context4, view2, this.aXYSYCVY, null);
                    }
                } else {
                    Db8eU7XV.MY3jR mY3jR4 = Db8eU7XV.eszJ2B0a;
                    Context context5 = this.eszJ2B0a;
                    view2 = this.osx7Pl0E;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view2 = null;
                    }
                    mY3jR4.bzHsCEa(context5, view2, this.aXYSYCVY, null);
                }
            } else {
                customScratchableRelativeLayout.setVisibility(0);
                customScratchableRelativeLayout.setContentDescription(this.eszJ2B0a.getString(Mp.HicDZW.accessibility_scratch_cards));
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                View view10 = this.osx7Pl0E;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                    view10 = null;
                }
                ?? FindViewById = view10.findViewById(Mp.W7Cnq5.scratch_image);
                Intrinsics.checkNotNullExpressionValue(FindViewById, "findViewById(...)");
                objectRef.element = FindViewById;
                if (this.aXYSYCVY.luckyDraw.booleanValue()) {
                    net.one97.paytm.vipcashback.utils.EY5bX.MY3jR mY3jR5 = net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a;
                    View view11 = this.osx7Pl0E;
                    if (view11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view11 = null;
                    }
                    mY3jR5.qLLw0g(view11, this.aXYSYCVY);
                    View view12 = this.osx7Pl0E;
                    if (view12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view12 = null;
                    }
                    mY3jR5.mTWLV(view12, this.aXYSYCVY);
                    View view13 = this.osx7Pl0E;
                    if (view13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view13 = null;
                    }
                    mY3jR5.yxejkub(view13, this.aXYSYCVY);
                } else {
                    View view14 = this.osx7Pl0E;
                    if (view14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view14 = null;
                    }
                    ((AppCompatImageView) view14.findViewById(Mp.W7Cnq5.lock_card_icon)).setVisibility(8);
                    View view15 = this.osx7Pl0E;
                    if (view15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view15 = null;
                    }
                    ((AppCompatImageView) view15.findViewById(Mp.W7Cnq5.lock_card_background_image)).setVisibility(8);
                    View view16 = this.osx7Pl0E;
                    if (view16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view16 = null;
                    }
                    ((TextView) view16.findViewById(Mp.W7Cnq5.lockCardTopText)).setVisibility(8);
                    View view17 = this.osx7Pl0E;
                    if (view17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view17 = null;
                    }
                    ((TextView) view17.findViewById(Mp.W7Cnq5.lockCardTopSubText)).setVisibility(8);
                    View view18 = this.osx7Pl0E;
                    if (view18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view18 = null;
                    }
                    ((TextView) view18.findViewById(Mp.W7Cnq5.unlockTextBackgroundView)).setVisibility(8);
                    View view19 = this.osx7Pl0E;
                    if (view19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view19 = null;
                    }
                    ((TextView) view19.findViewById(Mp.W7Cnq5.unlockText)).getVisibility();
                }
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = !this.zDWsfFRp ? (ImageView) objectRef.element : 0;
                if (Build.VERSION.SDK_INT < 26) {
                    net.one97.paytm.vipcashback.utils.EY5bX.MY3jR mY3jR6 = net.one97.paytm.vipcashback.utils.EY5bX.eszJ2B0a;
                    if (mY3jR6.zDWsfFRp()) {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a).aXYSYCVY(), this.aXYSYCVY.scratch_card_image, null, 2, null).pv6OM(mY3jR6.osx7Pl0E(this.eszJ2B0a.getResources().getDimensionPixelOffset(Mp.N1vNRFSd.scrath_card_height)), mY3jR6.osx7Pl0E(this.eszJ2B0a.getResources().getDimensionPixelOffset(Mp.N1vNRFSd.scrath_card_width))).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)).gbFHS2((ImageView) objectRef2.element, new AAnYcst(objectRef2, objectRef));
                    } else {
                        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), this.aXYSYCVY.scratch_card_image, null, 2, null).aXYSYCVY().gbFHS2((ImageView) objectRef2.element, new RFQ3AA8(objectRef));
                    }
                } else {
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a).aB0u11(Integer.valueOf(Mp.XbU7b.sc_place_holder)), this.aXYSYCVY.scratch_card_image, null, 2, null).aXYSYCVY().gbFHS2((ImageView) objectRef2.element, new RFQ3AA8(objectRef));
                }
            }
        } else {
            customScratchableRelativeLayout.setVisibility(8);
            View view20 = this.osx7Pl0E;
            if (view20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view20 = null;
            }
            ((ConstraintLayout) view20.findViewById(Mp.W7Cnq5.scratch_card_before_rootview)).setEnabled(true);
            if (this.eszJ2B0a instanceof V2ScratchCardCarouselActivity) {
                String strIvfTYNl2 = Zp.RFQ3AA8.N1vNRFSd.eszJ2B0a.ivfTYNl();
                ScratchCardData scratchCardData4 = this.aXYSYCVY;
                if (scratchCardData4 != null && (str = scratchCardData4.originalRedeemptionType) != null) {
                    str3 = str;
                }
                if (StringsKt.equals(strIvfTYNl2, str3, true)) {
                    Db8eU7XV.MY3jR mY3jR7 = Db8eU7XV.eszJ2B0a;
                    Context context6 = this.eszJ2B0a;
                    View view21 = this.osx7Pl0E;
                    if (view21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view21 = null;
                    }
                    ScratchCardData scratchCardData5 = this.aXYSYCVY;
                    Context context7 = this.eszJ2B0a;
                    Intrinsics.checkNotNull(context7, "null cannot be cast to non-null type net.one97.paytm.v2.features.scratchcard.v2.V2ScratchCardCarouselActivity");
                    mY3jR7.bzHsCEa(context6, view21, scratchCardData5, ((V2ScratchCardCarouselActivity) context7).getHeaderItemCallbackListener());
                } else {
                    Db8eU7XV.MY3jR mY3jR8 = Db8eU7XV.eszJ2B0a;
                    Context context8 = this.eszJ2B0a;
                    view = this.osx7Pl0E;
                    if (view == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        view = null;
                    }
                    mY3jR8.bzHsCEa(context8, view, this.aXYSYCVY, null);
                }
            } else {
                Db8eU7XV.MY3jR mY3jR9 = Db8eU7XV.eszJ2B0a;
                Context context9 = this.eszJ2B0a;
                view = this.osx7Pl0E;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                    view = null;
                }
                mY3jR9.bzHsCEa(context9, view, this.aXYSYCVY, null);
            }
        }
        View view22 = this.osx7Pl0E;
        if (view22 != null) {
            return view22;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ Ref.ObjectRef aXYSYCVY;
        public final /* synthetic */ Ref.ObjectRef eLbhX59K;

        public AAnYcst(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
            this.aXYSYCVY = objectRef;
            this.eLbhX59K = objectRef2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Bitmap bitmap, B7.LNd998w lNd998w) {
            ImageView imageView;
            if (!QChIE25g.this.mTWLV() && (imageView = (ImageView) this.aXYSYCVY.element) != null) {
                Intrinsics.checkNotNull(bitmap);
                imageView.setImageBitmap(bitmap);
            }
            if (QChIE25g.this.mTWLV()) {
                ImageView imageView2 = (ImageView) this.eLbhX59K.element;
                Intrinsics.checkNotNull(bitmap);
                imageView2.setImageBitmap(bitmap);
            } else {
                QChIE25g.this.oZ7qYn();
            }
            Db8eU7XV.MY3jR mY3jR = Db8eU7XV.eszJ2B0a;
            Context contextUTIfLNK0 = QChIE25g.this.uTIfLNK0();
            View view = QChIE25g.this.osx7Pl0E;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mView");
                view = null;
            }
            mY3jR.bzHsCEa(contextUTIfLNK0, view, QChIE25g.this.q1ORKN(), null);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }

    @Override // L1.XbU7b.RFQ3AA8
    public void eszJ2B0a(L1.XbU7b xbU7b, float f10) {
    }
}
