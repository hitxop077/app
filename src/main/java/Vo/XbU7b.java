package Vo;

import Io.MandateItem;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.paytm.utility.imagelib.VVpVRy;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.JQAVH;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.databinding.Gyx10a;
import net.one97.storefront.utils.SFConstants;
import p746yj.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 &2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0018¨\u0006("}, d2 = {"LVo/XbU7b;", "LDo/AAnYcst;", "<init>", "()V", "", "impInfo", "Landroid/text/Spanned;", "zQo6G", "(Ljava/lang/String;)Landroid/text/Spanned;", "", "wPmIc", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/upi/databinding/Gyx10a;", "binding", "nZA6mbkU", "(Lnet/one97/paytm/upi/databinding/Gyx10a;)V", "yhZm6", "kizXFy", "eKMa02P", "eYV4OT", "LIo/HicDZW;", "njNibPNp", "LIo/HicDZW;", "mandateItem", "vo5p9AUA", "Lnet/one97/paytm/upi/databinding/Gyx10a;", "tGEOvI2", "()Lnet/one97/paytm/upi/databinding/Gyx10a;", "ncaY0ovd", "gmzPK", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XbU7b extends Do.AAnYcst {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MandateItem mandateItem;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Gyx10a binding;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ XbU7b aXYSYCVY;
        public final /* synthetic */ Gyx10a eszJ2B0a;

        public AAnYcst(Gyx10a gyx10a, XbU7b xbU7b) {
            this.eszJ2B0a = gyx10a;
            this.aXYSYCVY = xbU7b;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.ca3iT.setText("");
            TextView nameInitials = this.eszJ2B0a.ca3iT;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.eszJ2B0a(nameInitials);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.zigsCJW.setImageResource(HicDZW.paytm_blue);
            TextView nameInitials = this.eszJ2B0a.ca3iT;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.osx7Pl0E(nameInitials);
            TextView textView = this.eszJ2B0a.ca3iT;
            MandateItem mandateItem = this.aXYSYCVY.mandateItem;
            if (mandateItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem = null;
            }
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(mandateItem.getPayee().getUserName())));
        }
    }

    /* JADX INFO: renamed from: Vo.XbU7b$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(MandateItem mandateItem, FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(mandateItem, "mandateItem");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            XbU7b xbU7b = new XbU7b();
            Bundle bundle = new Bundle();
            bundle.putSerializable("mandate_item", mandateItem);
            xbU7b.setArguments(bundle);
            xbU7b.show(fragmentManager, "");
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ XbU7b aXYSYCVY;
        public final /* synthetic */ Gyx10a eszJ2B0a;

        public RFQ3AA8(Gyx10a gyx10a, XbU7b xbU7b) {
            this.eszJ2B0a = gyx10a;
            this.aXYSYCVY = xbU7b;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eszJ2B0a.ca3iT.setText("");
            TextView nameInitials = this.eszJ2B0a.ca3iT;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.eszJ2B0a(nameInitials);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.eszJ2B0a.zigsCJW.setImageResource(HicDZW.paytm_blue);
            TextView nameInitials = this.eszJ2B0a.ca3iT;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.osx7Pl0E(nameInitials);
            TextView textView = this.eszJ2B0a.ca3iT;
            MandateItem mandateItem = this.aXYSYCVY.mandateItem;
            if (mandateItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem = null;
            }
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(mandateItem.getPayee().getUserName())));
        }
    }

    public static final void awwDYus(XbU7b xbU7b, View view) {
        xbU7b.yhZm6();
        Vo.RFQ3AA8.Companion companion = Vo.RFQ3AA8.INSTANCE;
        MandateItem mandateItem = xbU7b.mandateItem;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        FragmentManager childFragmentManager = xbU7b.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        companion.eszJ2B0a(mandateItem, childFragmentManager);
    }

    public static final void sxFvHXY(XbU7b xbU7b, View view) {
        xbU7b.dismiss();
    }

    private final Spanned zQo6G(String impInfo) {
        if (impInfo == null || StringsKt.isBlank(impInfo)) {
            return null;
        }
        return Html.fromHtml(impInfo, 0);
    }

    public final void eKMa02P() {
        if (this.binding != null) {
            Gyx10a gyx10aTGEOvI2 = tGEOvI2();
            gyx10aTGEOvI2.cOkM2.setText(getString(net.one97.paytm.upi.Gyx10a.upi_payment_request_for));
            MandateItem mandateItem = this.mandateItem;
            MandateItem mandateItem2 = null;
            if (mandateItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem = null;
            }
            String imageUrl = mandateItem.getPayee().getImageUrl();
            if (imageUrl != null && !StringsKt.isBlank(imageUrl)) {
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context context = gyx10aTGEOvI2.zigsCJW.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null).aB0u11(Integer.valueOf(HicDZW.paytm_blue)).oZ7qYn();
                MandateItem mandateItem3 = this.mandateItem;
                if (mandateItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                    mandateItem3 = null;
                }
                VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jROZ7qYn, mandateItem3.getPayee().getImageUrl(), null, 2, null).gbFHS2(gyx10aTGEOvI2.zigsCJW, new RFQ3AA8(gyx10aTGEOvI2, this));
                return;
            }
            gyx10aTGEOvI2.zigsCJW.setImageResource(HicDZW.paytm_blue);
            TextView nameInitials = gyx10aTGEOvI2.ca3iT;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.osx7Pl0E(nameInitials);
            TextView textView = gyx10aTGEOvI2.ca3iT;
            MandateItem mandateItem4 = this.mandateItem;
            if (mandateItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            } else {
                mandateItem2 = mandateItem4;
            }
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(mandateItem2.getPayee().getUserName())));
        }
    }

    public final void eYV4OT() {
        MandateItem mandateItem = this.mandateItem;
        if (mandateItem == null || this.binding == null) {
            return;
        }
        MandateItem mandateItem2 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        if (mandateItem.checkIsIpoTxn()) {
            kizXFy();
        } else {
            eKMa02P();
        }
        MandateItem mandateItem3 = this.mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem3 = null;
        }
        Spanned spannedZQo6G = zQo6G(mandateItem3.getImpInfo());
        if (spannedZQo6G == null || StringsKt.isBlank(spannedZQo6G)) {
            return;
        }
        TextView textView = tGEOvI2().i2VlO;
        MandateItem mandateItem4 = this.mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
        } else {
            mandateItem2 = mandateItem4;
        }
        textView.setText(zQo6G(mandateItem2.getImpInfo()));
    }

    public final void kizXFy() {
        if (this.binding != null) {
            Gyx10a gyx10aTGEOvI2 = tGEOvI2();
            gyx10aTGEOvI2.cOkM2.setText(getString(net.one97.paytm.upi.Gyx10a.ipo_payment_request_for));
            gyx10aTGEOvI2.vskcqLTQ.setText(getString(net.one97.paytm.upi.Gyx10a.ipo_money_will_be_blocked_from_your_detail_screen));
            MandateItem mandateItem = this.mandateItem;
            MandateItem mandateItem2 = null;
            if (mandateItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem = null;
            }
            String imageUrl = mandateItem.getPayee().getImageUrl();
            if (imageUrl != null && !StringsKt.isBlank(imageUrl)) {
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context context = gyx10aTGEOvI2.zigsCJW.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null).aB0u11(Integer.valueOf(HicDZW.paytm_blue)).oZ7qYn(), imageUrl, null, 2, null).gbFHS2(gyx10aTGEOvI2.zigsCJW, new AAnYcst(gyx10aTGEOvI2, this));
                return;
            }
            gyx10aTGEOvI2.zigsCJW.setImageResource(HicDZW.paytm_blue);
            TextView nameInitials = gyx10aTGEOvI2.ca3iT;
            Intrinsics.checkNotNullExpressionValue(nameInitials, "nameInitials");
            ZKBAd.osx7Pl0E(nameInitials);
            TextView textView = gyx10aTGEOvI2.ca3iT;
            MandateItem mandateItem3 = this.mandateItem;
            if (mandateItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            } else {
                mandateItem2 = mandateItem3;
            }
            textView.setText(ZTkvew3.egsKh(ZKBAd.dUI84(mandateItem2.getPayee().getUserName())));
        }
    }

    public final void nZA6mbkU(Gyx10a binding) {
        String strD3penA;
        TextView tvImportantLabel = binding.ytgMq;
        Intrinsics.checkNotNullExpressionValue(tvImportantLabel, "tvImportantLabel");
        ExtensionsKt.rtsRj(tvImportantLabel, Lx1jI.upi_ic_important);
        TextView textView = binding.bBHqyf;
        MandateItem mandateItem = this.mandateItem;
        MandateItem mandateItem2 = null;
        if (mandateItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem = null;
        }
        textView.setText(ZKBAd.dUI84(mandateItem.getPayee().getUserName()));
        TextView textView2 = binding.xnFvJEz;
        MandateItem mandateItem3 = this.mandateItem;
        if (mandateItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem3 = null;
        }
        textView2.setText(mandateItem3.getPayee().getVpa());
        TextView textView3 = binding.vo5p9AUA;
        MandateItem mandateItem4 = this.mandateItem;
        if (mandateItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem4 = null;
        }
        if (Intrinsics.areEqual(mandateItem4.getAmountRule(), "MAX")) {
            String string = getString(net.one97.paytm.upi.Gyx10a.upi_mandate_upto);
            MandateItem mandateItem5 = this.mandateItem;
            if (mandateItem5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem5 = null;
            }
            String strZPJpxWz = net.one97.paytm.pluginupi.common.utils.VVpVRy.zPJpxWz(mandateItem5.getAmount());
            Intrinsics.checkNotNullExpressionValue(strZPJpxWz, "formatNumber(...)");
            strD3penA = string + " " + ExtensionsKt.d3penA(strZPJpxWz);
        } else {
            MandateItem mandateItem6 = this.mandateItem;
            if (mandateItem6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem6 = null;
            }
            String strZPJpxWz2 = net.one97.paytm.pluginupi.common.utils.VVpVRy.zPJpxWz(mandateItem6.getAmount());
            Intrinsics.checkNotNullExpressionValue(strZPJpxWz2, "formatNumber(...)");
            strD3penA = ExtensionsKt.d3penA(strZPJpxWz2);
        }
        textView3.setText(strD3penA);
        binding.zigsCJW.setCircularBorder(true, (int) getResources().getDimension(JQAVH.dimen_2dp));
        TextView textView4 = binding.lw3QOa;
        int i10 = net.one97.paytm.upi.Gyx10a.upi_umn_no;
        MandateItem mandateItem7 = this.mandateItem;
        if (mandateItem7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem7 = null;
        }
        textView4.setText(getString(i10, mandateItem7.getUmn()));
        TextView textView5 = binding.sRtu3PUY;
        int i11 = net.one97.paytm.upi.Gyx10a.upi_rrn;
        MandateItem mandateItem8 = this.mandateItem;
        if (mandateItem8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem8 = null;
        }
        textView5.setText(getString(i11, mandateItem8.getRrn()));
        TextView textView6 = binding.fdmP9GD;
        MandateItem mandateItem9 = this.mandateItem;
        if (mandateItem9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem9 = null;
        }
        String bankName = mandateItem9.getPayer().getBankName();
        Intrinsics.checkNotNull(bankName);
        MandateItem mandateItem10 = this.mandateItem;
        if (mandateItem10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem10 = null;
        }
        textView6.setText(bankName + " " + ZTkvew3.eTQUrp(mandateItem10.getPayer().getBankAccount()));
        binding.qLTwSRg.setOnClickListener(new View.OnClickListener() { // from class: Vo.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.awwDYus(this.njNibPNp, view);
            }
        });
        binding.pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: Vo.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.sxFvHXY(this.njNibPNp, view);
            }
        });
        MandateItem mandateItem11 = this.mandateItem;
        if (mandateItem11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
            mandateItem11 = null;
        }
        if (Intrinsics.areEqual(mandateItem11.getType(), PostPaymentConstants.MANDATE_TYPE_RM)) {
            binding.vskcqLTQ.setText(getString(net.one97.paytm.upi.Gyx10a.money_will_be_paid_from_your_txt));
            binding.i2VlO.setText(getString(net.one97.paytm.upi.Gyx10a.mandate_important_note));
        } else {
            MandateItem mandateItem12 = this.mandateItem;
            if (mandateItem12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                mandateItem12 = null;
            }
            if (Intrinsics.areEqual(mandateItem12.getType(), "ONETIME")) {
                binding.vskcqLTQ.setText(getString(net.one97.paytm.upi.Gyx10a.payment_on_hold_in));
                MandateItem mandateItem13 = this.mandateItem;
                if (mandateItem13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                    mandateItem13 = null;
                }
                String validityStartDate = mandateItem13.getValidityStartDate();
                if (validityStartDate != null && validityStartDate.length() != 0) {
                    MandateItem mandateItem14 = this.mandateItem;
                    if (mandateItem14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                        mandateItem14 = null;
                    }
                    String validityEndDate = mandateItem14.getValidityEndDate();
                    if (validityEndDate != null && validityEndDate.length() != 0) {
                        TextView textView7 = binding.i2VlO;
                        int i12 = net.one97.paytm.upi.Gyx10a.mandate_important_note_validity;
                        MandateItem mandateItem15 = this.mandateItem;
                        if (mandateItem15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                            mandateItem15 = null;
                        }
                        String strIvfTYNl = ZTkvew3.ivfTYNl("ddMMyyyy", "dd MMM yyyy", mandateItem15.getValidityStartDate());
                        MandateItem mandateItem16 = this.mandateItem;
                        if (mandateItem16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mandateItem");
                        } else {
                            mandateItem2 = mandateItem16;
                        }
                        textView7.setText(getString(i12, strIvfTYNl, ZTkvew3.ivfTYNl("ddMMyyyy", "dd MMM yyyy", mandateItem2.getValidityEndDate())));
                    }
                }
            }
        }
        eYV4OT();
    }

    public final void ncaY0ovd(Gyx10a gyx10a) {
        Intrinsics.checkNotNullParameter(gyx10a, "<set-?>");
        this.binding = gyx10a;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Serializable serializable = requireArguments().getSerializable("mandate_item");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.mandate.data.model.MandateItem");
        this.mandateItem = (MandateItem) serializable;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ncaY0ovd(Gyx10a.eszJ2B0a(view));
        nZA6mbkU(tGEOvI2());
    }

    public final Gyx10a tGEOvI2() {
        Gyx10a gyx10a = this.binding;
        if (gyx10a != null) {
            return gyx10a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override // Do.AAnYcst
    public int wPmIc() {
        return SFMiYa.bottom_sheet_mandate_details;
    }

    public final void yhZm6() {
        EY5bX.eszJ2B0a.eszJ2B0a(getActivity(), "", "View_more_bottomsheet_clicked", "/Automatic_Payment_create_post-transaction", "", "", "");
    }
}
