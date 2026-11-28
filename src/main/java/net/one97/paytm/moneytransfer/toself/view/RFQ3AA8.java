package net.one97.paytm.moneytransfer.toself.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.ZTkvew3;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 extends RecyclerView.GU39Hcg {
    public static final AAnYcst cOkM2 = new AAnYcst(null);
    public static final int sRtu3PUY = 8;
    public static final String ytgMq = RFQ3AA8.class.getSimpleName();
    public boolean bBHqyf;
    public boolean ca3iT;
    public boolean dNE3s;
    public final Map fdmP9GD;
    public boolean gmzPK;
    public boolean i2VlO;
    public List njNibPNp;
    public boolean pz7TsV;
    public final InterfaceC1688RFQ3AA8 vo5p9AUA;
    public boolean vskcqLTQ;
    public Pair xINpNt2d;
    public ZTkvew3 xnFvJEz;
    public int zYD7SXW6;
    public Integer zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public final net.one97.paytm.moneytransfer.databinding.Jg4Z0Io9 njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Nf.AAnYcst $bankAccount;
            final /* synthetic */ boolean $isUpiLiteAccount;
            final /* synthetic */ net.one97.paytm.moneytransfer.databinding.Jg4Z0Io9 $this_with;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ RFQ3AA8 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(net.one97.paytm.moneytransfer.databinding.Jg4Z0Io9 jg4Z0Io9, boolean z10, RFQ3AA8 rfq3aa8, Nf.AAnYcst aAnYcst, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$this_with = jg4Z0Io9;
                this.$isUpiLiteAccount = z10;
                this.this$0 = rfq3aa8;
                this.$bankAccount = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$this_with, this.$isUpiLiteAccount, this.this$0, this.$bankAccount, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x008a  */
            /* JADX WARN: Code duplicated, block: B:29:0x009d  */
            /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
            /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
            /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
            /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SpannableString spannableString;
                SpannableString spannableString2;
                TextView textView;
                TextView textView2;
                Bitmap bitmap;
                TextView textView3;
                SpannableString spannableString3;
                TextView textView4;
                CharSequence titleOfAccount;
                Bitmap bitmapBsO5Vo;
                Drawable drawableOsx7Pl0E;
                TextView textView5;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextView textView6 = this.$this_with.fdmP9GD;
                    if (!this.$isUpiLiteAccount) {
                        titleOfAccount = this.$bankAccount.getTitleOfAccount();
                        textView4 = textView6;
                    } else if (UhFXwfhx.pOWyalWZ.q1ORKN().xdu68()) {
                        spannableString = new SpannableString(this.$this_with.xnFvJEz.getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_to_self_upi_lite_title) + " . ");
                        try {
                            ZTkvew3 zTkvew3 = this.this$0.xnFvJEz;
                            if (zTkvew3 != null) {
                                this.L$0 = spannableString;
                                this.L$1 = textView6;
                                this.L$2 = textView6;
                                this.label = 1;
                                Object objRjljd6i = zTkvew3.rjljd6i(this);
                                if (objRjljd6i == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                TextView textView7 = textView6;
                                obj = objRjljd6i;
                                spannableString2 = spannableString;
                                textView = textView7;
                                textView5 = textView7;
                            } else {
                                textView2 = textView6;
                                bitmap = null;
                            }
                            spannableString3 = spannableString;
                            textView3 = textView2;
                        } catch (Exception unused) {
                            spannableString2 = spannableString;
                            textView = textView6;
                            textView3 = textView;
                            spannableString3 = spannableString2;
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            p078cf.GU39Hcg gU39Hcg = p078cf.GU39Hcg.eszJ2B0a;
                            bitmapBsO5Vo = gU39Hcg.bsO5Vo(bitmap, (int) gU39Hcg.aXYSYCVY(20.0f), (int) gU39Hcg.aXYSYCVY(20.0f));
                        } else {
                            bitmapBsO5Vo = null;
                        }
                        if (bitmapBsO5Vo != null) {
                            drawableOsx7Pl0E = new BitmapDrawable(this.$this_with.zYD7SXW6.getContext().getResources(), bitmapBsO5Vo);
                        } else {
                            drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this.$this_with.xnFvJEz.getContext(), net.one97.paytm.moneytransfer.NUIvmoc.thunder_upi_lite);
                        }
                        if (drawableOsx7Pl0E != null) {
                            drawableOsx7Pl0E.setBounds(0, 0, drawableOsx7Pl0E.getIntrinsicWidth(), drawableOsx7Pl0E.getIntrinsicHeight());
                        }
                        Of.MY3jR mY3jR = drawableOsx7Pl0E != null ? new Of.MY3jR(drawableOsx7Pl0E) : null;
                        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) spannableString3, ".", 0, false, 6, (Object) null);
                        spannableString3.setSpan(mY3jR, iIndexOf$default, iIndexOf$default + 1, 17);
                        textView4 = textView3;
                        titleOfAccount = spannableString3;
                    } else {
                        String string = this.$this_with.xnFvJEz.getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_to_self_upi_lite_title);
                        Intrinsics.checkNotNull(string);
                        titleOfAccount = string;
                        textView4 = textView6;
                    }
                    textView4.setText(titleOfAccount);
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TextView textView8 = (TextView) this.L$2;
                textView = (TextView) this.L$1;
                spannableString2 = (SpannableString) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    textView5 = textView8;
                    textView = textView;
                } catch (Exception unused2) {
                    textView3 = textView;
                    spannableString3 = spannableString2;
                    bitmap = null;
                }
                bitmap = (Bitmap) obj;
                spannableString = spannableString2;
                textView2 = textView5;
                spannableString3 = spannableString;
                textView3 = textView2;
                if (bitmap != null) {
                    p078cf.GU39Hcg gU39Hcg2 = p078cf.GU39Hcg.eszJ2B0a;
                    bitmapBsO5Vo = gU39Hcg2.bsO5Vo(bitmap, (int) gU39Hcg2.aXYSYCVY(20.0f), (int) gU39Hcg2.aXYSYCVY(20.0f));
                } else {
                    bitmapBsO5Vo = null;
                }
                if (bitmapBsO5Vo != null) {
                    drawableOsx7Pl0E = new BitmapDrawable(this.$this_with.zYD7SXW6.getContext().getResources(), bitmapBsO5Vo);
                } else {
                    drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this.$this_with.xnFvJEz.getContext(), net.one97.paytm.moneytransfer.NUIvmoc.thunder_upi_lite);
                }
                if (drawableOsx7Pl0E != null) {
                    drawableOsx7Pl0E.setBounds(0, 0, drawableOsx7Pl0E.getIntrinsicWidth(), drawableOsx7Pl0E.getIntrinsicHeight());
                }
                if (drawableOsx7Pl0E != null) {
                }
                int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) spannableString3, ".", 0, false, 6, (Object) null);
                spannableString3.setSpan(mY3jR, iIndexOf$default2, iIndexOf$default2 + 1, 17);
                textView4 = textView3;
                titleOfAccount = spannableString3;
                textView4.setText(titleOfAccount);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[Ae.AAnYcst.N1vNRFSd.values().length];
                try {
                    iArr[Ae.AAnYcst.N1vNRFSd.SHOW_LITE_BALANCE_SCREEN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Ae.AAnYcst.N1vNRFSd.SHOW_ACTIVATE_LITE_SCREEN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(RFQ3AA8 rfq3aa8, net.one97.paytm.moneytransfer.databinding.Jg4Z0Io9 binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        public static final void eTQUrp(RFQ3AA8 rfq3aa8, LNd998w lNd998w, Nf.AAnYcst aAnYcst, View view) {
            if (rfq3aa8.gmzPK) {
                return;
            }
            rfq3aa8.zYD7SXW6 = lNd998w.getAdapterPosition();
            rfq3aa8.xINpNt2d = null;
            rfq3aa8.vo5p9AUA.jpIDt(aAnYcst, lNd998w.getBindingAdapterPosition());
        }

        public static final void jdF33N(boolean z10, RFQ3AA8 rfq3aa8, Nf.AAnYcst aAnYcst, LNd998w lNd998w, View view) {
            String ifsc;
            if (z10) {
                rfq3aa8.vo5p9AUA.csdTuPIG(aAnYcst, lNd998w.getBindingAdapterPosition());
                return;
            }
            if (!rfq3aa8.bBHqyf || (ifsc = aAnYcst.getIfsc()) == null || !StringsKt.contains$default((CharSequence) ifsc, (CharSequence) p497q7.SFMiYa.PAYTM_IFSC, false, 2, (Object) null) || rfq3aa8.ca3iT) {
                if (aAnYcst.getAccRefId() != null) {
                    rfq3aa8.vo5p9AUA.gGesuy64(aAnYcst, lNd998w.getBindingAdapterPosition());
                }
            } else {
                ConstraintLayout root = lNd998w.njNibPNp.ytgMq.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(root, "root");
                Je.LNd998w.rjljd6i(root, 600L, 10.0f, 1.5f);
            }
        }

        public static final void mK94T(RFQ3AA8 rfq3aa8, Nf.AAnYcst aAnYcst, LNd998w lNd998w, View view) {
            rfq3aa8.vo5p9AUA.hob1ko(aAnYcst, lNd998w.getBindingAdapterPosition());
        }

        public static final void nyeBEo(TextView textView, String str) {
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new StyleSpan(1), StringsKt.indexOf$default((CharSequence) str, "₹", 0, false, 6, (Object) null), str.length(), 33);
            textView.setText(spannableString);
        }

        public static final void wtGiK9b(RFQ3AA8 rfq3aa8, Nf.AAnYcst aAnYcst, LNd998w lNd998w, View view) {
            rfq3aa8.vo5p9AUA.vzUOf(aAnYcst, false, lNd998w.getBindingAdapterPosition());
        }

        /* JADX WARN: Code duplicated, block: B:33:0x009e  */
        public final void eImdmIyv(final Nf.AAnYcst bankAccount) {
            boolean z10;
            int i10;
            String liteBalanceString;
            String ifsc;
            int[] iArr;
            Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
            O0DWnU.eszJ2B0a("SelfAdapter", "Bind");
            final boolean z11 = bankAccount.getType() == 4;
            net.one97.paytm.moneytransfer.databinding.Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
            final RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            if (rfq3aa8.gmzPK && getAdapterPosition() == rfq3aa8.zYD7SXW6) {
                LottieAnimationView lottieLoader = jg4Z0Io9.sRtu3PUY;
                Intrinsics.checkNotNullExpressionValue(lottieLoader, "lottieLoader");
                net.one97.paytm.upi.common.util.N1vNRFSd.eLbhX59K(lottieLoader, true, true);
            } else {
                LottieAnimationView lottieLoader2 = jg4Z0Io9.sRtu3PUY;
                Intrinsics.checkNotNullExpressionValue(lottieLoader2, "lottieLoader");
                net.one97.paytm.upi.common.util.N1vNRFSd.eLbhX59K(lottieLoader2, false, true);
            }
            TextView textView = jg4Z0Io9.zigsCJW;
            if (!z11) {
                Intrinsics.checkNotNull(textView);
                if (!bankAccount.getMpinSet() || rfq3aa8.fdmP9GD.containsKey(bankAccount.getAccRefId())) {
                    z10 = false;
                } else {
                    LottieAnimationView lottieLoader3 = jg4Z0Io9.sRtu3PUY;
                    Intrinsics.checkNotNullExpressionValue(lottieLoader3, "lottieLoader");
                    if (ExtensionsKt.qLLw0g(lottieLoader3)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                ExtensionsKt.c1pvtY(textView, z10);
                textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.toself.view.N1vNRFSd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RFQ3AA8.LNd998w.eTQUrp(rfq3aa8, this, bankAccount, view);
                    }
                });
            } else if (UhFXwfhx.pOWyalWZ.q1ORKN().tGEOvI2()) {
                Intrinsics.checkNotNull(textView);
                Nf.MY3jR liteItem = bankAccount.getLiteItem();
                ExtensionsKt.c1pvtY(textView, (liteItem != null ? liteItem.getToSelfUpiLiteState() : null) == Ae.AAnYcst.N1vNRFSd.SHOW_CHECK_BALANCE_SCREEN);
                textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.toself.view.LNd998w
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RFQ3AA8.LNd998w.mK94T(rfq3aa8, bankAccount, this, view);
                    }
                });
            } else {
                textView.setVisibility(4);
            }
            if (rfq3aa8.pz7TsV) {
                jg4Z0Io9.vskcqLTQ.setText(ZKBAd.dUI84(bankAccount.getAccountType()) + " Account");
                String accountType = bankAccount.getAccountType();
                if (accountType == null || accountType.length() == 0) {
                    jg4Z0Io9.vskcqLTQ.setVisibility(8);
                    i10 = 0;
                } else {
                    jg4Z0Io9.vskcqLTQ.setVisibility(0);
                    i10 = 1;
                }
            } else {
                i10 = 0;
            }
            if (rfq3aa8.dNE3s) {
                jg4Z0Io9.xINpNt2d.setText(ZKBAd.dUI84(bankAccount.getBranchAddress()));
                String branchAddress = bankAccount.getBranchAddress();
                if (branchAddress == null || branchAddress.length() == 0) {
                    jg4Z0Io9.xINpNt2d.setVisibility(8);
                } else {
                    jg4Z0Io9.xINpNt2d.setVisibility(0);
                    i10++;
                }
            }
            if (rfq3aa8.i2VlO) {
                jg4Z0Io9.pz7TsV.setText(bankAccount.getCustomerName());
                String customerName = bankAccount.getCustomerName();
                if (customerName == null || customerName.length() == 0) {
                    jg4Z0Io9.pz7TsV.setVisibility(8);
                    jg4Z0Io9.cOkM2.setVisibility(8);
                } else {
                    jg4Z0Io9.pz7TsV.setVisibility(0);
                    jg4Z0Io9.cOkM2.setVisibility(0);
                    i10++;
                }
            }
            if (rfq3aa8.bBHqyf && (ifsc = bankAccount.getIfsc()) != null && StringsKt.contains$default((CharSequence) ifsc, (CharSequence) p497q7.SFMiYa.PAYTM_IFSC, false, 2, (Object) null)) {
                i10++;
                this.njNibPNp.ytgMq.vo5p9AUA.setVisibility(0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                Integer num = rfq3aa8.zigsCJW;
                if (num != null) {
                    int iIntValue = num.intValue();
                    iArr = new int[]{iIntValue, iIntValue};
                } else {
                    iArr = null;
                }
                GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
                gradientDrawable.setCornerRadius(p078cf.GU39Hcg.eszJ2B0a.aXYSYCVY(10.0f));
                this.njNibPNp.ytgMq.vo5p9AUA.setBackground(gradientDrawable);
                Context context = this.njNibPNp.ytgMq.gmzPK.getContext();
                Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
                Intrinsics.checkNotNull(context);
                int iEszJ2B0a = xbU7b.eszJ2B0a(context, net.one97.paytm.moneytransfer.U080F.textNegativeStrong, fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.moneytransfer.VI3TfJlk.error_color));
                int iEszJ2B0a2 = xbU7b.eszJ2B0a(context, net.one97.paytm.moneytransfer.U080F.textNeutralStrong, fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.moneytransfer.VI3TfJlk.color_e8edf3));
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(iEszJ2B0a & 16777215)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String str2 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(iEszJ2B0a2 & 16777215)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                String string = context.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_to_self_freeze_info_v3, str, str2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.njNibPNp.ytgMq.gmzPK.setText(Html.fromHtml(string, 63));
                if (!rfq3aa8.ca3iT) {
                    this.njNibPNp.lw3QOa.setVisibility(4);
                }
            } else {
                this.njNibPNp.ytgMq.vo5p9AUA.setVisibility(8);
                this.njNibPNp.lw3QOa.setVisibility(0);
            }
            if (i10 > 0) {
                z3luKc();
            }
            jg4Z0Io9.ca3iT.setVisibility(8);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(rfq3aa8.vo5p9AUA.pnM8H(), null, null, new AAnYcst(jg4Z0Io9, z11, rfq3aa8, bankAccount, null), 3, null);
            TextView textView2 = jg4Z0Io9.vo5p9AUA;
            if (z11) {
                Nf.MY3jR liteItem2 = bankAccount.getLiteItem();
                Ae.AAnYcst.N1vNRFSd toSelfUpiLiteState = liteItem2 != null ? liteItem2.getToSelfUpiLiteState() : null;
                int i11 = toSelfUpiLiteState == null ? -1 : MY3jR.eszJ2B0a[toSelfUpiLiteState.ordinal()];
                if (i11 == 1) {
                    Intrinsics.checkNotNull(textView2);
                    ExtensionsKt.c1pvtY(textView2, true);
                    Context context2 = jg4Z0Io9.xnFvJEz.getContext();
                    int i12 = net.one97.paytm.moneytransfer.XR9Xco.mt_available_balance_bold;
                    Nf.MY3jR liteItem3 = bankAccount.getLiteItem();
                    String string2 = context2.getString(i12, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl(liteItem3 != null ? liteItem3.getLiteBalanceString() : null));
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    nyeBEo(textView2, string2);
                    int iGYrer6 = UhFXwfhx.pOWyalWZ.q1ORKN().gYrer6();
                    Nf.MY3jR liteItem4 = bankAccount.getLiteItem();
                    Double doubleOrNull = (liteItem4 == null || (liteBalanceString = liteItem4.getLiteBalanceString()) == null) ? null : StringsKt.toDoubleOrNull(liteBalanceString);
                    if (iGYrer6 <= 0 || doubleOrNull == null || doubleOrNull.doubleValue() >= iGYrer6) {
                        TextView balanceTag = jg4Z0Io9.gmzPK;
                        Intrinsics.checkNotNullExpressionValue(balanceTag, "balanceTag");
                        ExtensionsKt.c1pvtY(balanceTag, false);
                    } else {
                        TextView balanceTag2 = jg4Z0Io9.gmzPK;
                        Intrinsics.checkNotNullExpressionValue(balanceTag2, "balanceTag");
                        ExtensionsKt.c1pvtY(balanceTag2, true);
                    }
                } else if (i11 != 2) {
                    Intrinsics.checkNotNull(textView2);
                    ExtensionsKt.c1pvtY(textView2, false);
                    TextView balanceTag3 = jg4Z0Io9.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(balanceTag3, "balanceTag");
                    ExtensionsKt.c1pvtY(balanceTag3, false);
                } else {
                    Intrinsics.checkNotNull(textView2);
                    ExtensionsKt.c1pvtY(textView2, true);
                    TextView balanceTag4 = jg4Z0Io9.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(balanceTag4, "balanceTag");
                    ExtensionsKt.c1pvtY(balanceTag4, false);
                    textView2.setText(jg4Z0Io9.xnFvJEz.getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_to_self_activate_your_upi_lite));
                }
            } else {
                Intrinsics.checkNotNull(textView2);
                ExtensionsKt.c1pvtY(textView2, rfq3aa8.fdmP9GD.containsKey(bankAccount.getAccRefId()));
                TextView balanceTag5 = jg4Z0Io9.gmzPK;
                Intrinsics.checkNotNullExpressionValue(balanceTag5, "balanceTag");
                ExtensionsKt.c1pvtY(balanceTag5, false);
                O0DWnU.eszJ2B0a("MTChat", bankAccount.getAccountType());
                String string3 = jg4Z0Io9.xnFvJEz.getContext().getString(net.one97.paytm.moneytransfer.XR9Xco.mt_available_balance_bold, net.one97.paytm.pluginupi.common.utils.VVpVRy.ceTXybVl((String) rfq3aa8.fdmP9GD.get(bankAccount.getAccRefId())));
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                nyeBEo(textView2, string3);
            }
            TextView savingAcBalTextView = jg4Z0Io9.qLTwSRg;
            Intrinsics.checkNotNullExpressionValue(savingAcBalTextView, "savingAcBalTextView");
            ZKBAd.eszJ2B0a(savingAcBalTextView);
            TextView fixedDepositBalTextView = jg4Z0Io9.bBHqyf;
            Intrinsics.checkNotNullExpressionValue(fixedDepositBalTextView, "fixedDepositBalTextView");
            ZKBAd.eszJ2B0a(fixedDepositBalTextView);
            TextView textView3 = jg4Z0Io9.kEFka3;
            if (bankAccount.getAccRefId() == null || z11) {
                Intrinsics.checkNotNull(textView3);
                ExtensionsKt.c1pvtY(textView3, false);
            } else {
                Intrinsics.checkNotNull(textView3);
                ExtensionsKt.c1pvtY(textView3, !bankAccount.getMpinSet());
                textView3.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.toself.view.XbU7b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RFQ3AA8.LNd998w.wtGiK9b(rfq3aa8, bankAccount, this, view);
                    }
                });
            }
            jg4Z0Io9.xnFvJEz.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.toself.view.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RFQ3AA8.LNd998w.jdF33N(z11, rfq3aa8, bankAccount, this, view);
                }
            });
        }

        public final void fk0tr(Nf.AAnYcst bankAccount) {
            Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
            net.one97.paytm.moneytransfer.databinding.Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
            if (bankAccount.getType() == 4) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context = jg4Z0Io9.zYD7SXW6.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).bJd1xA("TPAP_MONEYTRANSFER", "/mt_p2p_to_self_account"), bankAccount.getBankLogoUrl(), null, 2, null);
                int i10 = net.one97.paytm.moneytransfer.NUIvmoc.ic_upi_lite;
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), jg4Z0Io9.zYD7SXW6, null, 2, null);
                return;
            }
            String bankLogoUrl = bankAccount.getBankLogoUrl();
            if (bankLogoUrl == null || StringsKt.isBlank(bankLogoUrl) || !URLUtil.isValidUrl(bankAccount.getBankLogoUrl())) {
                Je.GU39Hcg.jdF33N(jg4Z0Io9.zYD7SXW6, bankAccount.getIfsc(), jg4Z0Io9.getRoot().getContext(), "/mt_p2p_to_self_account");
                Unit unit = Unit.INSTANCE;
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context2 = jg4Z0Io9.zYD7SXW6.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2).bJd1xA("TPAP_MONEYTRANSFER", "/mt_p2p_to_self_account"), bankAccount.getBankLogoUrl(), null, 2, null);
            int i11 = net.one97.paytm.moneytransfer.NUIvmoc.ic_mt_default_bank;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), jg4Z0Io9.zYD7SXW6, null, 2, null);
        }

        public final void z3luKc() {
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
            ConstraintLayout itemView = this.njNibPNp.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            rfq3aa8.mTWLV(itemView);
            rfq3aa8.uYRSwDm(net.one97.paytm.moneytransfer.O5Z56VT6.bankImage, 4);
            rfq3aa8.rjljd6i(itemView);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final net.one97.paytm.moneytransfer.databinding.MY3jR njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RFQ3AA8 rfq3aa8, net.one97.paytm.moneytransfer.databinding.MY3jR binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        public static final void bsO5Vo(RFQ3AA8 rfq3aa8, View view) {
            rfq3aa8.vo5p9AUA.dUMDR3();
        }

        public final void bind() {
            net.one97.paytm.moneytransfer.databinding.MY3jR mY3jR = this.njNibPNp;
            final RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
            mY3jR.getRoot().setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.moneytransfer.toself.view.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RFQ3AA8.MY3jR.bsO5Vo(rfq3aa8, view);
                }
            });
            TextView textView = mY3jR.vo5p9AUA;
            Context context = this.njNibPNp.getRoot().getContext();
            int i10 = net.one97.paytm.moneytransfer.XR9Xco.mt_add_bank_account;
            textView.setText(context.getString(i10));
            mY3jR.vo5p9AUA.setContentDescription(this.njNibPNp.getRoot().getContext().getString(i10));
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.toself.view.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1688RFQ3AA8 {
        void csdTuPIG(Nf.AAnYcst aAnYcst, int i10);

        void dUMDR3();

        void gGesuy64(Nf.AAnYcst aAnYcst, int i10);

        ZTkvew3 hdY4U1I();

        void hob1ko(Nf.AAnYcst aAnYcst, int i10);

        void jpIDt(Nf.AAnYcst aAnYcst, int i10);

        androidx.lifecycle.O5Z56VT6 pnM8H();

        void vzUOf(Nf.AAnYcst aAnYcst, boolean z10, int i10);
    }

    public RFQ3AA8(List list, InterfaceC1688RFQ3AA8 listener) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = list;
        this.vo5p9AUA = listener;
        this.zYD7SXW6 = -1;
        this.fdmP9GD = new LinkedHashMap();
        this.vskcqLTQ = true;
        this.ca3iT = true;
    }

    public final void c1pvtY(List newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.njNibPNp = newList;
        O0DWnU.eszJ2B0a("SelfAdapter", p497q7.SFMiYa.TAB_HEADING_ADD_MONEY);
        notifyDataSetChanged();
    }

    public final void eImdmIyv() {
        this.xnFvJEz = this.vo5p9AUA.hdY4U1I();
    }

    public final void eTQUrp(boolean z10, boolean z11, boolean z12) {
        this.pz7TsV = z10;
        this.dNE3s = z11;
        this.i2VlO = z12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.njNibPNp.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return ((Nf.AAnYcst) this.njNibPNp.get(i10)).getType();
    }

    public final void jdF33N(boolean z10) {
        this.gmzPK = z10;
        O0DWnU.eszJ2B0a("SelfAdapter", "Loader");
        int i10 = this.zYD7SXW6;
        notifyItemChanged(i10, Integer.valueOf(i10));
    }

    public final void mK94T(String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        this.fdmP9GD.remove(accRefId);
        O0DWnU.eszJ2B0a("SelfAdapter", "Remove");
        List list = this.njNibPNp;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Nf.AAnYcst aAnYcst = (Nf.AAnYcst) obj;
            if (!Intrinsics.areEqual(aAnYcst.getAccRefId(), accRefId) || aAnYcst.getType() == 3) {
                arrayList.add(obj);
            }
        }
        this.njNibPNp = arrayList;
        notifyDataSetChanged();
    }

    public final void nyeBEo(String accRefId, String balance) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(balance, "balance");
        O0DWnU.eszJ2B0a("SelfAdapter", SDKConstants.GA_KEY_BALANCE);
        this.fdmP9GD.put(accRefId, balance);
        int i10 = this.zYD7SXW6;
        notifyItemChanged(i10, Integer.valueOf(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((holder instanceof LNd998w) && payloads.isEmpty()) {
            ((LNd998w) holder).fk0tr((Nf.AAnYcst) this.njNibPNp.get(i10));
        }
        super.onBindViewHolder(holder, i10, payloads);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == 1 || i10 == 4) {
            net.one97.paytm.moneytransfer.databinding.Jg4Z0Io9 jg4Z0Io9ELbhX59K = net.one97.paytm.moneytransfer.databinding.Jg4Z0Io9.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(jg4Z0Io9ELbhX59K, "inflate(...)");
            return new LNd998w(this, jg4Z0Io9ELbhX59K);
        }
        net.one97.paytm.moneytransfer.databinding.MY3jR mY3jRELbhX59K = net.one97.paytm.moneytransfer.databinding.MY3jR.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "inflate(...)");
        return new MY3jR(this, mY3jRELbhX59K);
    }

    public final void wtGiK9b(Integer num, boolean z10, boolean z11) {
        this.zigsCJW = num;
        this.ca3iT = z10;
        this.bBHqyf = z11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof LNd998w) {
            ((LNd998w) holder).eImdmIyv((Nf.AAnYcst) this.njNibPNp.get(i10));
        } else if (holder instanceof MY3jR) {
            ((MY3jR) holder).bind();
        }
    }
}
