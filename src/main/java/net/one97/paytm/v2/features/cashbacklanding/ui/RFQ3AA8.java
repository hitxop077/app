package net.one97.paytm.v2.features.cashbacklanding.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 extends net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst {
    public boolean ca3iT;
    public boolean pz7TsV;
    public final int zYD7SXW6;
    public boolean zigsCJW;
    public final int vo5p9AUA = -1;
    public final int gmzPK = -2;
    public final int xINpNt2d = 1;
    public final ArrayList fdmP9GD = new ArrayList();
    public final ArrayList vskcqLTQ = new ArrayList();
    public String dNE3s = "";
    public int i2VlO = -1;
    public Stack bBHqyf = new Stack();
    public Stack xnFvJEz = new Stack();

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ RFQ3AA8 njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(RFQ3AA8 rfq3aa8, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = rfq3aa8;
        }

        public final void n84TFkA9() {
            if (this.njNibPNp.n84TFkA9()) {
                try {
                    RFQ3AA8 rfq3aa8 = this.njNibPNp;
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    int iEImdmIyv = rfq3aa8.eImdmIyv(itemView, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
                    RFQ3AA8 rfq3aa9 = this.njNibPNp;
                    View itemView2 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    int iEImdmIyv2 = rfq3aa9.eImdmIyv(itemView2, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white);
                    RFQ3AA8 rfq3aa10 = this.njNibPNp;
                    View itemView3 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                    int iEImdmIyv3 = rfq3aa10.eImdmIyv(itemView3, Mp.RFQ3AA8.textNeutralMedium, Mp.LNd998w.color_8ba6c1);
                    this.itemView.setBackgroundColor(iEImdmIyv);
                    TextView textView = (TextView) this.itemView.findViewById(Mp.W7Cnq5.paginationEndTitle);
                    if (textView != null) {
                        textView.setTextColor(iEImdmIyv2);
                    }
                    TextView textView2 = (TextView) this.itemView.findViewById(Mp.W7Cnq5.paginationEndSubtitle);
                    if (textView2 != null) {
                        textView2.setTextColor(iEImdmIyv3);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public q2br1ibc.HicDZW dNE3s;
        public ImageView fdmP9GD;
        public TextView gmzPK;
        public final /* synthetic */ RFQ3AA8 i2VlO;
        public ImageView njNibPNp;
        public TextView pz7TsV;
        public ImageView vo5p9AUA;
        public TextView vskcqLTQ;
        public TextView xINpNt2d;
        public TextView zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $contextOfView;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$contextOfView = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$contextOfView, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(this.$contextOfView, "cashback_offers", "cashback_won_cta_clicked", new ArrayList(), null, "cashback_won_details", "cashback");
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 $offer;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$offer = rfq3aa8;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$1$lambda$0(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jR, LNd998w lNd998w) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jR, lNd998w.njNibPNp, null, 2, null);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return LNd998w.this.new MY3jR(this.$offer, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.LayoutParams layoutParams2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                final LNd998w lNd998w = LNd998w.this;
                View view = lNd998w.itemView;
                if (view != null) {
                    net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = this.$offer;
                    com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRAB0u11 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), rfq3aa8.zPJpxWz(), null, 2, null).oZ7qYn().aB0u11(Boxing.boxInt(Mp.XbU7b.cashback_placeholder));
                    ImageView imageView = lNd998w.njNibPNp;
                    int i10 = 0;
                    int i11 = (imageView == null || (layoutParams2 = imageView.getLayoutParams()) == null) ? 0 : layoutParams2.height;
                    ImageView imageView2 = lNd998w.njNibPNp;
                    if (imageView2 != null && (layoutParams = imageView2.getLayoutParams()) != null) {
                        i10 = layoutParams.width;
                    }
                    final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPv6OM = c1237MY3jRAB0u11.pv6OM(i11, i10);
                    view.post(new Runnable() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.XbU7b
                        @Override // java.lang.Runnable
                        public final void run() {
                            RFQ3AA8.LNd998w.MY3jR.invokeSuspend$lambda$1$lambda$0(c1237MY3jRPv6OM, lNd998w);
                        }
                    });
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(RFQ3AA8 rfq3aa8, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.i2VlO = rfq3aa8;
            this.njNibPNp = (ImageView) itemView.findViewById(Mp.W7Cnq5.offerLogo);
            this.vo5p9AUA = (ImageView) itemView.findViewById(Mp.W7Cnq5.offerImage);
            this.gmzPK = (TextView) itemView.findViewById(Mp.W7Cnq5.dateStatus);
            this.zYD7SXW6 = (TextView) itemView.findViewById(Mp.W7Cnq5.amount);
            this.xINpNt2d = (TextView) itemView.findViewById(Mp.W7Cnq5.rupeeAmount);
            this.fdmP9GD = (ImageView) itemView.findViewById(Mp.W7Cnq5.offerImagebg);
            this.vskcqLTQ = (TextView) itemView.findViewById(Mp.W7Cnq5.cashbackStatusText);
            this.pz7TsV = (TextView) itemView.findViewById(Mp.W7Cnq5.cashbackPointsTitle);
            q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = new q2br1ibc.SFMiYa().bsO5Vo().rJCQt16(0, itemView.getContext().getResources().getDimension(Mp.N1vNRFSd.dimen_4dp)).uTIfLNK0();
            Intrinsics.checkNotNullExpressionValue(sFMiYaUTIfLNK0, "build(...)");
            this.dNE3s = new q2br1ibc.HicDZW(sFMiYaUTIfLNK0);
        }

        public static final void eImdmIyv(LNd998w lNd998w, RFQ3AA8 rfq3aa8, net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa9, View view) {
            Function2 function2QLLw0g;
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            View itemView = lNd998w.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            companion.jdF33N(itemView);
            ArrayList arrayList = rfq3aa8.fdmP9GD;
            Integer numValueOf = arrayList != null ? Integer.valueOf(arrayList.indexOf(rfq3aa9)) : null;
            if (numValueOf == null || numValueOf.intValue() < 0 || (function2QLLw0g = rfq3aa8.qLLw0g()) == null) {
                return;
            }
            function2QLLw0g.invoke(numValueOf, rfq3aa8.dNE3s);
        }

        public static final void mK94T(LNd998w lNd998w, net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8, View view) {
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(lNd998w.itemView.getContext(), rfq3aa8.ivfTYNl());
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(lNd998w.itemView.getContext(), null), 3, null);
        }

        /* JADX WARN: Code duplicated, block: B:73:0x017e  */
        /* JADX WARN: Code duplicated, block: B:75:0x0184  */
        /* JADX WARN: Code duplicated, block: B:77:0x018a  */
        /* JADX WARN: Code duplicated, block: B:78:0x0196  */
        public final void c1pvtY(final net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 offer, int i10) {
            String strZ3luKc;
            RFQ3AA8 rfq3aa8;
            TextView textView;
            String strOsx7Pl0E;
            TextView textView2;
            TextView textView3;
            Intrinsics.checkNotNullParameter(offer, "offer");
            TextView textView4 = this.pz7TsV;
            if (textView4 != null) {
                textView4.setText(offer.jAM6dcNA());
            }
            if (this.i2VlO.n84TFkA9() && (textView3 = this.pz7TsV) != null) {
                RFQ3AA8 rfq3aa9 = this.i2VlO;
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                textView3.setTextColor(rfq3aa9.eImdmIyv(itemView, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white));
            }
            TextView textView5 = this.zYD7SXW6;
            if (textView5 != null) {
                if (offer.zDWsfFRp() == Zp.RFQ3AA8.MY3jR.eszJ2B0a.aXYSYCVY() && (textView2 = this.xINpNt2d) != null) {
                    textView2.setVisibility(0);
                }
                String strK1RnCK1W = CommonMethods.eszJ2B0a.k1RnCK1W(offer.mTWLV());
                textView5.setText(strK1RnCK1W);
            }
            String strZPJpxWz = offer.zPJpxWz();
            Unit unit = null;
            if (strZPJpxWz != null && strZPJpxWz.length() != 0) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(offer, null), 3, null);
            }
            if (offer.c1pvtY()) {
                TextView textView6 = this.gmzPK;
                if (textView6 != null) {
                    textView6.setTextColor(Color.parseColor("#FF9D00"));
                    textView6.setText(textView6.getResources().getText(Mp.HicDZW.pending));
                }
                TextView textView7 = this.zYD7SXW6;
                if (textView7 != null) {
                    textView7.setTextColor(Color.parseColor("#FF9D00"));
                }
                TextView textView8 = this.xINpNt2d;
                if (textView8 != null) {
                    textView8.setTextColor(Color.parseColor("#FF9D00"));
                }
            } else {
                TextView textView9 = this.gmzPK;
                if (textView9 != null) {
                    textView9.setTextColor(Color.parseColor("#8BA6C1"));
                    if (offer.uYRSwDm() != null) {
                        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                        Long lUYRSwDm = offer.uYRSwDm();
                        Intrinsics.checkNotNull(lUYRSwDm);
                        strZ3luKc = companion.z3luKc(lUYRSwDm.longValue(), "dd MMM");
                    } else {
                        strZ3luKc = "";
                    }
                    textView9.setText(strZ3luKc);
                }
                TextView textView10 = this.zYD7SXW6;
                if (textView10 != null) {
                    textView10.setTextColor(Color.parseColor("#21C17A"));
                }
                TextView textView11 = this.xINpNt2d;
                if (textView11 != null) {
                    textView11.setTextColor(Color.parseColor("#21C17A"));
                }
            }
            net.one97.paytm.vipcashback.utils.MY3jR mY3jR = net.one97.paytm.vipcashback.utils.MY3jR.eszJ2B0a;
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            mY3jR.eszJ2B0a(itemView2);
            View view = this.itemView;
            final RFQ3AA8 rfq3aa10 = this.i2VlO;
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RFQ3AA8.LNd998w.eImdmIyv(this.njNibPNp, rfq3aa10, offer, view2);
                }
            });
            if (offer.zDWsfFRp() != Zp.RFQ3AA8.MY3jR.eszJ2B0a.aXYSYCVY()) {
                ImageView imageView = this.vo5p9AUA;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                TextView textView12 = this.vskcqLTQ;
                if (textView12 != null) {
                    textView12.setVisibility(8);
                }
                ImageView imageView2 = this.fdmP9GD;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    return;
                }
                return;
            }
            ImageView imageView3 = this.vo5p9AUA;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = this.fdmP9GD;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            String strUTIfLNK0 = offer.uTIfLNK0();
            if (strUTIfLNK0 == null || strUTIfLNK0.length() == 0) {
                TextView textView13 = this.vskcqLTQ;
                if (textView13 != null) {
                    textView13.setVisibility(8);
                    return;
                }
                return;
            }
            q2br1ibc.HicDZW hicDZW = this.dNE3s;
            if (hicDZW != null) {
                RFQ3AA8 rfq3aa11 = this.i2VlO;
                if (rfq3aa11.n84TFkA9()) {
                    View itemView3 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                    hicDZW.oqgjooY(ColorStateList.valueOf(rfq3aa11.eImdmIyv(itemView3, Mp.RFQ3AA8.surface2, Mp.LNd998w.color_1d252d)));
                } else {
                    hicDZW.oqgjooY(fc6oya3h.RFQ3AA8.zDWsfFRp(this.itemView.getContext(), Mp.LNd998w.color_E7F1F8));
                }
                TextView textView14 = this.vskcqLTQ;
                if (textView14 != null) {
                    B7egvu.ax4dV(textView14, this.dNE3s);
                    textView14.setVisibility(0);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    rfq3aa8 = this.i2VlO;
                    textView = this.vskcqLTQ;
                    if (textView != null) {
                        if (rfq3aa8.n84TFkA9()) {
                            textView.setBackgroundColor(rfq3aa8.eImdmIyv(textView, Mp.RFQ3AA8.surface2, Mp.LNd998w.color_1d252d));
                        } else {
                            textView.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), Mp.LNd998w.color_E7F1F8));
                        }
                        textView.setVisibility(0);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            } else {
                rfq3aa8 = this.i2VlO;
                textView = this.vskcqLTQ;
                if (textView != null) {
                    if (rfq3aa8.n84TFkA9()) {
                        textView.setBackgroundColor(rfq3aa8.eImdmIyv(textView, Mp.RFQ3AA8.surface2, Mp.LNd998w.color_1d252d));
                    } else {
                        textView.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(textView.getContext(), Mp.LNd998w.color_E7F1F8));
                    }
                    textView.setVisibility(0);
                    Unit unit3 = Unit.INSTANCE;
                }
            }
            String strOsx7Pl0E2 = offer.osx7Pl0E();
            String str = strOsx7Pl0E2 != null ? strOsx7Pl0E2 : "";
            String strIvfTYNl = offer.ivfTYNl();
            if (strIvfTYNl == null || StringsKt.isBlank(strIvfTYNl) || (strOsx7Pl0E = offer.osx7Pl0E()) == null || StringsKt.isBlank(strOsx7Pl0E) || !offer.c1pvtY()) {
                if (this.i2VlO.n84TFkA9()) {
                    TextView textView15 = this.vskcqLTQ;
                    if (textView15 != null) {
                        RFQ3AA8 rfq3aa12 = this.i2VlO;
                        View itemView4 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
                        textView15.setTextColor(rfq3aa12.eImdmIyv(itemView4, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white));
                    }
                } else {
                    TextView textView16 = this.vskcqLTQ;
                    if (textView16 != null) {
                        textView16.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), Mp.LNd998w.color_101010));
                    }
                }
                TextView textView17 = this.vskcqLTQ;
                if (textView17 != null) {
                    textView17.setText(offer.uTIfLNK0());
                    return;
                }
                return;
            }
            TextView textView18 = this.vskcqLTQ;
            if (textView18 != null) {
                textView18.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.v2.features.cashbacklanding.ui.N1vNRFSd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RFQ3AA8.LNd998w.mK94T(this.njNibPNp, offer, view2);
                    }
                });
            }
            int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(this.itemView.getContext(), this.i2VlO.n84TFkA9() ? Mp.LNd998w.color_006FBF : Mp.LNd998w.color_004299);
            q2br1ibc.HicDZW hicDZW2 = this.dNE3s;
            if (hicDZW2 != null) {
                hicDZW2.oqgjooY(ColorStateList.valueOf(iELbhX59K));
            }
            TextView textView19 = this.vskcqLTQ;
            if (textView19 != null) {
                q2br1ibc.HicDZW hicDZW3 = this.dNE3s;
                if (hicDZW3 != null) {
                    B7egvu.ax4dV(textView19, hicDZW3);
                } else {
                    textView19.setBackgroundColor(iELbhX59K);
                }
                textView19.setTextColor(-1);
                textView19.setText(offer.uTIfLNK0() + ". " + str);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ RFQ3AA8 njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RFQ3AA8 rfq3aa8, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = rfq3aa8;
        }

        public final void n84TFkA9(net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 offer, int i10) {
            Intrinsics.checkNotNullParameter(offer, "offer");
            View view = this.itemView;
            int i11 = Mp.W7Cnq5.heading;
            ((TextView) view.findViewById(i11)).setText(offer.dUI84());
            if (this.njNibPNp.n84TFkA9()) {
                try {
                    RFQ3AA8 rfq3aa8 = this.njNibPNp;
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    int iEImdmIyv = rfq3aa8.eImdmIyv(itemView, Mp.RFQ3AA8.surface2, Mp.LNd998w.color_1d252d);
                    RFQ3AA8 rfq3aa9 = this.njNibPNp;
                    View itemView2 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    int iEImdmIyv2 = rfq3aa9.eImdmIyv(itemView2, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white);
                    this.itemView.setBackgroundColor(iEImdmIyv);
                    TextView textView = (TextView) this.itemView.findViewById(i11);
                    if (textView != null) {
                        textView.setTextColor(iEImdmIyv2);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.v2.features.cashbacklanding.ui.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C2078RFQ3AA8 extends RecyclerView.GMtmhHQ {
        public final /* synthetic */ RFQ3AA8 njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2078RFQ3AA8(RFQ3AA8 rfq3aa8, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.njNibPNp = rfq3aa8;
        }

        public final void n84TFkA9() {
            View childAt;
            if (this.njNibPNp.n84TFkA9()) {
                try {
                    RFQ3AA8 rfq3aa8 = this.njNibPNp;
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    int iEImdmIyv = rfq3aa8.eImdmIyv(itemView, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
                    RFQ3AA8 rfq3aa9 = this.njNibPNp;
                    View itemView2 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    int i10 = Mp.RFQ3AA8.textNeutralStrong;
                    int i11 = Mp.LNd998w.white;
                    int iEImdmIyv2 = rfq3aa9.eImdmIyv(itemView2, i10, i11);
                    RFQ3AA8 rfq3aa10 = this.njNibPNp;
                    View itemView3 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                    int iEImdmIyv3 = rfq3aa10.eImdmIyv(itemView3, Mp.RFQ3AA8.borderNeutralWeak, i11);
                    this.itemView.setBackgroundColor(iEImdmIyv);
                    TextView textView = (TextView) this.itemView.findViewById(Mp.W7Cnq5.transactionHistoryTitle);
                    if (textView != null) {
                        textView.setTextColor(iEImdmIyv2);
                    }
                    TextView textView2 = (TextView) this.itemView.findViewById(Mp.W7Cnq5.transactionHistoryPeriod);
                    if (textView2 != null) {
                        textView2.setTextColor(iEImdmIyv2);
                    }
                    View view = this.itemView;
                    ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup == null || (childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1)) == null || (childAt instanceof TextView)) {
                        return;
                    }
                    childAt.setBackgroundColor(iEImdmIyv3);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n84TFkA9() {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                return hicDZWELbhX59K.isDarkModeEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean bsO5Vo(int i10) {
        return this.ca3iT && i10 == getItemCount() - 1;
    }

    public final void c1pvtY(ArrayList arrayList) {
        String strFk0tr;
        this.vskcqLTQ.clear();
        this.zigsCJW = eTQUrp(arrayList);
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        String str = "";
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa8 = (net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) next;
            if (rfq3aa8.uYRSwDm() != null) {
                CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
                Long lUYRSwDm = rfq3aa8.uYRSwDm();
                Intrinsics.checkNotNull(lUYRSwDm);
                strFk0tr = companion.fk0tr(lUYRSwDm.longValue(), "MMMM yyyy");
            } else {
                strFk0tr = "";
            }
            if (this.vskcqLTQ.size() == 0) {
                net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa9 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(null, null, null, null, 0, false, 63, null);
                rfq3aa9.z3luKc(strFk0tr);
                this.vskcqLTQ.add(rfq3aa9);
            } else if (!StringsKt.equals(strFk0tr, str, true)) {
                net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8 rfq3aa10 = new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(null, null, null, null, 0, false, 63, null);
                rfq3aa10.z3luKc(strFk0tr);
                this.vskcqLTQ.add(rfq3aa10);
            }
            this.vskcqLTQ.add(rfq3aa8);
            str = strFk0tr;
        }
    }

    public final int eImdmIyv(View view, int i10, int i11) {
        try {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(view.getContext(), Kc.Lx1jI.Theme_Paytm_Dark_Translucent_v3);
            TypedValue typedValue = new TypedValue();
            if (!contextThemeWrapper.getTheme().resolveAttribute(i10, typedValue, true)) {
                return fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), i11);
            }
            int i12 = typedValue.resourceId;
            return i12 != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(contextThemeWrapper, i12) : typedValue.data;
        } catch (Exception unused) {
            return fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), i11);
        }
    }

    public final boolean eTQUrp(ArrayList arrayList) {
        return this.i2VlO == Zp.RFQ3AA8.AAnYcst.eszJ2B0a.osx7Pl0E() && !arrayList.isEmpty();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        int size = this.vskcqLTQ.size() + oyaOvpOs();
        return this.ca3iT ? size + 1 : size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        if (sMxPLer(i10)) {
            return this.vo5p9AUA;
        }
        if (bsO5Vo(i10)) {
            return this.gmzPK;
        }
        Object obj = this.vskcqLTQ.get(nyeBEo(i10));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) obj).dUI84() != null ? this.zYD7SXW6 : this.xINpNt2d;
    }

    public final void mK94T(boolean z10) {
        if (this.i2VlO != Zp.RFQ3AA8.AAnYcst.eszJ2B0a.osx7Pl0E()) {
            return;
        }
        boolean z11 = z10 && !this.fdmP9GD.isEmpty();
        if (this.ca3iT == z11) {
            return;
        }
        this.ca3iT = z11;
        notifyDataSetChanged();
    }

    public final int nyeBEo(int i10) {
        return i10 - oyaOvpOs();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C2078RFQ3AA8) {
            ((C2078RFQ3AA8) holder).n84TFkA9();
            return;
        }
        if (holder instanceof AAnYcst) {
            ((AAnYcst) holder).n84TFkA9();
            return;
        }
        if (holder instanceof LNd998w) {
            Object obj = this.vskcqLTQ.get(nyeBEo(i10));
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            ((LNd998w) holder).c1pvtY((net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) obj, i10);
            return;
        }
        if (holder instanceof MY3jR) {
            Object obj2 = this.vskcqLTQ.get(nyeBEo(i10));
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            ((MY3jR) holder).n84TFkA9((net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8) obj2, i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == this.vo5p9AUA) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.cashback_won_list_intro_header, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new C2078RFQ3AA8(this, viewInflate);
        }
        if (i10 == this.gmzPK) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.cashback_won_list_end_footer, parent, false);
            Intrinsics.checkNotNull(viewInflate2);
            return new AAnYcst(this, viewInflate2);
        }
        if (i10 == this.xINpNt2d) {
            if (this.bBHqyf.isEmpty()) {
                View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.cashback_points_list_item, parent, false);
                Intrinsics.checkNotNull(viewInflate3);
                return new LNd998w(this, viewInflate3);
            }
            Object objPop = this.bBHqyf.pop();
            Intrinsics.checkNotNullExpressionValue(objPop, "pop(...)");
            return new LNd998w(this, (View) objPop);
        }
        if (this.xnFvJEz.isEmpty()) {
            View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.date_headling_layout, parent, false);
            Intrinsics.checkNotNull(viewInflate4);
            return new MY3jR(this, viewInflate4);
        }
        Object objPop2 = this.xnFvJEz.pop();
        Intrinsics.checkNotNullExpressionValue(objPop2, "pop(...)");
        return new MY3jR(this, (View) objPop2);
    }

    public final int oyaOvpOs() {
        return this.zigsCJW ? 1 : 0;
    }

    @Override // net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst
    public void rjljd6i(ArrayList data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = this.fdmP9GD;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList arrayList2 = this.fdmP9GD;
        if (arrayList2 != null) {
            arrayList2.addAll(data);
        }
        c1pvtY(data);
        if (this.pz7TsV) {
            this.vskcqLTQ.add(new net.one97.paytm.v2.features.cashbacklanding.model.RFQ3AA8(null, null, null, null, Zp.RFQ3AA8.MY3jR.eszJ2B0a.q1ORKN(), false, 32, null));
        }
        notifyDataSetChanged();
    }

    public final boolean sMxPLer(int i10) {
        return this.zigsCJW && i10 == 0;
    }

    @Override // net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst
    public void uTIfLNK0(int i10) {
        this.i2VlO = i10;
    }

    @Override // net.one97.paytm.v2.features.cashbacklanding.ui.AAnYcst
    public void zPJpxWz(Stack customViewObj, Stack headerViewObj) {
        Intrinsics.checkNotNullParameter(customViewObj, "customViewObj");
        Intrinsics.checkNotNullParameter(headerViewObj, "headerViewObj");
        this.bBHqyf = customViewObj;
        this.xnFvJEz = headerViewObj;
    }
}
