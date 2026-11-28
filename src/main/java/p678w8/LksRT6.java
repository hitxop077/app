package p678w8;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.oauth.utils.DeviceBindingUtils;
import com.paytmbank.oauth.utils.OAuthUtils;
import com.paytmbank.oauth.viewmodel.BankOauthDeBVM;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p498q8.JQAVH;
import p498q8.N1vNRFSd;
import p498q8.XbU7b;
import p619u8.W7Cnq5;
import p765z8.PhoneNumberSimMappingData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 92\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J?\u0010\"\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020 H\u0002¢\u0006\u0004\b+\u0010,R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00108\u001a\b\u0012\u0004\u0012\u000205048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107¨\u0006;"}, d2 = {"Lw8/LksRT6;", "Lw8/AAnYcst;", "<init>", "()V", "", "initView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "oXxpXY", "()Ljava/lang/String;", "bPMWP", "rVUZ0kT", "Landroidx/constraintlayout/widget/ConstraintLayout;", "layout", "Landroidx/appcompat/widget/AppCompatImageView;", "imageView", "Landroidx/appcompat/widget/AppCompatTextView;", "textView", "selectionIcon", "", "index", "", "defaultSelect", "aDAs2Wj", "(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/appcompat/widget/AppCompatImageView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatImageView;IZ)V", "sxFvHXY", "()I", "dtqdTx", "l67YuttP", "Lz8/JQAVH;", "eYV4OT", "()Lz8/JQAVH;", "k5jtefQd", "()Z", "Lu8/W7Cnq5;", "zYD7SXW6", "Lu8/W7Cnq5;", "binding", "xINpNt2d", "I", "simSlotIndex", "", "Landroid/telephony/SubscriptionInfo;", "fdmP9GD", "Ljava/util/List;", "simSubscriptionList", "vskcqLTQ", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LksRT6 extends AAnYcst {

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public List simSubscriptionList = new ArrayList();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int simSlotIndex;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public W7Cnq5 binding;

    /* JADX INFO: renamed from: w8.LksRT6$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LksRT6 eszJ2B0a() {
            return new LksRT6();
        }

        public Companion() {
        }
    }

    public static final void cHqesYC(LksRT6 lksRT6, View view) {
        lksRT6.rVUZ0kT();
    }

    private final void initView() {
        W7Cnq5 w7Cnq5 = this.binding;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5 = null;
        }
        W7Cnq5 w7Cnq6 = w7Cnq5;
        try {
            AppCompatTextView appCompatTextView = w7Cnq6.cOkM2;
            int i10 = JQAVH.lbl_select_sim_card;
            DeviceBindingUtils deviceBindingUtils = DeviceBindingUtils.INSTANCE;
            String mobile = getMobile();
            String str = "";
            if (mobile == null) {
                mobile = "";
            }
            String mobileNumber$oauth_consumerAppRelease = deviceBindingUtils.formatMobileNumber$oauth_consumerAppRelease(mobile, "IN");
            if (mobileNumber$oauth_consumerAppRelease != null) {
                str = mobileNumber$oauth_consumerAppRelease;
            }
            appCompatTextView.setText(getString(i10, str));
        } catch (Exception e10) {
            e10.getMessage();
        }
        int iSxFvHXY = sxFvHXY();
        ConstraintLayout carrierSelection1 = w7Cnq6.gmzPK;
        Intrinsics.checkNotNullExpressionValue(carrierSelection1, "carrierSelection1");
        AppCompatImageView ivSIM1 = w7Cnq6.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(ivSIM1, "ivSIM1");
        AppCompatTextView tvCarrier1 = w7Cnq6.bBHqyf;
        Intrinsics.checkNotNullExpressionValue(tvCarrier1, "tvCarrier1");
        AppCompatImageView ivSelection1 = w7Cnq6.dNE3s;
        Intrinsics.checkNotNullExpressionValue(ivSelection1, "ivSelection1");
        aDAs2Wj(carrierSelection1, ivSIM1, tvCarrier1, ivSelection1, 0, iSxFvHXY != -1 && ((SubscriptionInfo) this.simSubscriptionList.get(0)).getSubscriptionId() == iSxFvHXY);
        ConstraintLayout carrierSelection2 = w7Cnq6.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(carrierSelection2, "carrierSelection2");
        AppCompatImageView ivSIM2 = w7Cnq6.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(ivSIM2, "ivSIM2");
        AppCompatTextView tvCarrier2 = w7Cnq6.xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(tvCarrier2, "tvCarrier2");
        AppCompatImageView ivSelection2 = w7Cnq6.i2VlO;
        Intrinsics.checkNotNullExpressionValue(ivSelection2, "ivSelection2");
        aDAs2Wj(carrierSelection2, ivSIM2, tvCarrier2, ivSelection2, 1, iSxFvHXY != -1 && ((SubscriptionInfo) this.simSubscriptionList.get(1)).getSubscriptionId() == iSxFvHXY);
        w7Cnq6.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: w8.Jg4Z0Io9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LksRT6.xdu68(this.njNibPNp, view);
            }
        });
        w7Cnq6.zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: w8.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LksRT6.cHqesYC(this.njNibPNp, view);
            }
        });
        w7Cnq6.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: w8.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LksRT6.y2LsG(this.njNibPNp, view);
            }
        });
    }

    public static final int oTNo2(SubscriptionInfo subscriptionInfo, SubscriptionInfo subscriptionInfo2) {
        return Intrinsics.compare(subscriptionInfo.getSimSlotIndex(), subscriptionInfo2.getSimSlotIndex());
    }

    public static final int verQq(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public static final void xdu68(LksRT6 lksRT6, View view) {
        lksRT6.bPMWP();
    }

    public static final void y2LsG(LksRT6 lksRT6, View view) {
        AAnYcst.dxmdhl6(lksRT6, false, "SELECT_SIM_CARD", false, 5, null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036  */
    public final void aDAs2Wj(ConstraintLayout layout, AppCompatImageView imageView, AppCompatTextView textView, AppCompatImageView selectionIcon, int index, boolean defaultSelect) {
        String lowerCase;
        String string;
        if (this.simSubscriptionList.isEmpty()) {
            return;
        }
        CharSequence carrierName = ((SubscriptionInfo) this.simSubscriptionList.get(index)).getCarrierName();
        textView.setText(carrierName);
        OAuthUtils oAuthUtils = OAuthUtils.eszJ2B0a;
        if (carrierName == null || (string = carrierName.toString()) == null) {
            lowerCase = "";
        } else {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            lowerCase = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        }
        String strZDWsfFRp = oAuthUtils.zDWsfFRp(lowerCase);
        ((SubscriptionInfo) this.simSubscriptionList.get(index)).getSubscriptionId();
        Objects.toString(carrierName);
        if (strZDWsfFRp != null && strZDWsfFRp.length() != 0) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(N1vNRFSd.dimen_26dp);
            Context context = getContext();
            if (context != null) {
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPv6OM = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), strZDWsfFRp, null, 2, null).pv6OM(dimensionPixelSize, dimensionPixelSize);
                int i10 = XbU7b.ic_chip_card;
                VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRPv6OM.zPJpxWz(Integer.valueOf(i10)).qLLw0g(Integer.valueOf(i10)).aB0u11(Integer.valueOf(i10)), imageView, null, 2, null);
            }
        } else if (Build.VERSION.SDK_INT <= 30) {
            imageView.setImageBitmap(((SubscriptionInfo) this.simSubscriptionList.get(index)).createIconBitmap(requireContext()));
        }
        if (!defaultSelect) {
            selectionIcon.setBackgroundResource(XbU7b.circle_not_selected);
        } else {
            selectionIcon.setBackgroundResource(XbU7b.circle_selected);
            layout.setBackground(RFQ3AA8.osx7Pl0E(requireContext(), XbU7b.selector_mobile_number_edit_text));
        }
    }

    public final void bPMWP() {
        W7Cnq5 w7Cnq5 = this.binding;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5 = null;
        }
        w7Cnq5.dNE3s.setBackgroundResource(XbU7b.circle_selected);
        w7Cnq5.i2VlO.setBackgroundResource(XbU7b.circle_not_selected);
        w7Cnq5.zYD7SXW6.setBackground(RFQ3AA8.osx7Pl0E(requireContext(), XbU7b.grey_rounded_corner));
        w7Cnq5.gmzPK.setBackground(RFQ3AA8.osx7Pl0E(requireContext(), XbU7b.selector_mobile_number_edit_text));
        w7Cnq5.dNE3s.setSelected(true);
        w7Cnq5.i2VlO.setSelected(false);
        this.simSlotIndex = 0;
        dtqdTx();
    }

    public final void dtqdTx() {
        String string;
        if (this.simSubscriptionList.isEmpty()) {
            return;
        }
        if (k5jtefQd()) {
            l67YuttP();
            return;
        }
        String strValueOf = String.valueOf(((SubscriptionInfo) this.simSubscriptionList.get(this.simSlotIndex)).getSubscriptionId());
        String iccId = ((SubscriptionInfo) this.simSubscriptionList.get(this.simSlotIndex)).getIccId();
        String str = "";
        if (iccId == null) {
            iccId = "";
        }
        CharSequence carrierName = ((SubscriptionInfo) this.simSubscriptionList.get(this.simSlotIndex)).getCarrierName();
        if (carrierName != null && (string = carrierName.toString()) != null) {
            str = string;
        }
        AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.LNd998w(true, strValueOf, iccId, str), false, 2, null);
    }

    public final PhoneNumberSimMappingData eYV4OT() {
        List<PhoneNumberSimMappingData> listIvfTYNl = OAuthUtils.eszJ2B0a.ivfTYNl();
        int subscriptionId = ((SubscriptionInfo) this.simSubscriptionList.get(this.simSlotIndex)).getSubscriptionId();
        PhoneNumberSimMappingData phoneNumberSimMappingData = null;
        for (PhoneNumberSimMappingData phoneNumberSimMappingData2 : listIvfTYNl) {
            if (phoneNumberSimMappingData2 != null && phoneNumberSimMappingData2.getSubscriptionInfo().getSubscriptionId() == subscriptionId) {
                phoneNumberSimMappingData = phoneNumberSimMappingData2;
            }
        }
        Objects.toString(phoneNumberSimMappingData);
        return phoneNumberSimMappingData;
    }

    public final boolean k5jtefQd() {
        String phoneNumber;
        PhoneNumberSimMappingData phoneNumberSimMappingDataEYV4OT = eYV4OT();
        return (phoneNumberSimMappingDataEYV4OT == null || (phoneNumber = phoneNumberSimMappingDataEYV4OT.getPhoneNumber()) == null || phoneNumber.length() <= 0 || Intrinsics.areEqual(phoneNumberSimMappingDataEYV4OT.getPhoneNumber(), getMobile())) ? false : true;
    }

    public final void l67YuttP() {
        String string;
        String strValueOf = String.valueOf(((SubscriptionInfo) this.simSubscriptionList.get(this.simSlotIndex)).getSubscriptionId());
        String iccId = ((SubscriptionInfo) this.simSubscriptionList.get(this.simSlotIndex)).getIccId();
        String str = "";
        if (iccId == null) {
            iccId = "";
        }
        CharSequence carrierName = ((SubscriptionInfo) this.simSubscriptionList.get(this.simSlotIndex)).getCarrierName();
        if (carrierName != null && (string = carrierName.toString()) != null) {
            str = string;
        }
        AAnYcst.nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(new BankOauthDeBVM.N1vNRFSd.LNd998w(strValueOf, iccId, str)), false, 2, null);
    }

    @Override // p678w8.AAnYcst
    public String oXxpXY() {
        String simpleName = LksRT6.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        W7Cnq5 w7Cnq5ELbhX59K = W7Cnq5.eLbhX59K(inflater, container, false);
        this.binding = w7Cnq5ELbhX59K;
        if (w7Cnq5ELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5ELbhX59K = null;
        }
        ConstraintLayout root = w7Cnq5ELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // p678w8.AAnYcst, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        List listAXYSYCVY = OAuthUtils.eszJ2B0a.aXYSYCVY();
        this.simSubscriptionList = listAXYSYCVY;
        if (!listAXYSYCVY.isEmpty()) {
            List list = this.simSubscriptionList;
            final Function2 function2 = new Function2() { // from class: w8.AXWzg4r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Integer.valueOf(LksRT6.oTNo2((SubscriptionInfo) obj, (SubscriptionInfo) obj2));
                }
            };
            CollectionsKt.sortWith(list, new Comparator() { // from class: w8.JmXmcSi
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return LksRT6.verQq(function2, obj, obj2);
                }
            });
        }
        initView();
    }

    public final void rVUZ0kT() {
        W7Cnq5 w7Cnq5 = this.binding;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            w7Cnq5 = null;
        }
        w7Cnq5.i2VlO.setBackgroundResource(XbU7b.circle_selected);
        w7Cnq5.dNE3s.setBackgroundResource(XbU7b.circle_not_selected);
        w7Cnq5.zYD7SXW6.setBackground(RFQ3AA8.osx7Pl0E(requireContext(), XbU7b.selector_mobile_number_edit_text));
        w7Cnq5.gmzPK.setBackground(RFQ3AA8.osx7Pl0E(requireContext(), XbU7b.grey_rounded_corner));
        w7Cnq5.i2VlO.setSelected(true);
        w7Cnq5.dNE3s.setSelected(false);
        this.simSlotIndex = 1;
        dtqdTx();
    }

    public final int sxFvHXY() {
        for (PhoneNumberSimMappingData phoneNumberSimMappingData : OAuthUtils.eszJ2B0a.ivfTYNl()) {
            if (phoneNumberSimMappingData != null && phoneNumberSimMappingData.getPhoneNumber().length() > 0 && Intrinsics.areEqual(phoneNumberSimMappingData.getPhoneNumber(), getMobile())) {
                return phoneNumberSimMappingData.getSubscriptionInfo().getSubscriptionId();
            }
        }
        return -1;
    }
}
