package net.one97.paytm.vipcashback.fragment;

import android.R;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.vipcashback.Facets;
import net.one97.paytm.common.entity.vipcashback.VoucherFilterItem;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.paytm.vipcashback.view.CustomFiltersList;
import net.one97.paytm.vipcashback.view.CustomRadioGroup;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J;\u0010\u001b\u001a\u00020\u000e2,\u0010\u001a\u001a(\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e0\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020 2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0019¢\u0006\u0004\b&\u0010'J7\u0010,\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020(0\u0011j\b\u0012\u0004\u0012\u00020(`\u0018H\u0002¢\u0006\u0004\b,\u0010-R*\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R*\u00102\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R>\u00105\u001a*\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010%\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00107R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010BR\u0016\u0010G\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010BR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lnet/one97/paytm/vipcashback/fragment/Bv3FS;", "Lsd/W7Cnq5;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/Facets;", "items", "kizXFy", "(Ljava/util/ArrayList;)V", "Lkotlin/Function2;", "Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", "Lkotlin/collections/ArrayList;", "", "dismissListner", "eKMa02P", "(Lkotlin/jvm/functions/Function2;)V", "mOfferType", "nZA6mbkU", "(Ljava/lang/Integer;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onActivityCreated", "(Landroid/os/Bundle;)V", "mStatus", "awwDYus", "(I)V", "", "category", "action", "eventLabels", "zECWbFJ", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "njNibPNp", "Ljava/util/ArrayList;", "filters", "vo5p9AUA", "statusOptions", "gmzPK", "Lkotlin/jvm/functions/Function2;", "mLister", "zYD7SXW6", "Ljava/lang/Integer;", "xINpNt2d", "fdmP9GD", "Landroid/view/View;", "filterListView", "Lnet/one97/paytm/vipcashback/view/CustomFiltersList;", "vskcqLTQ", "Lnet/one97/paytm/vipcashback/view/CustomFiltersList;", "filterList", "Landroid/widget/TextView;", "pz7TsV", "Landroid/widget/TextView;", "resetButton", "dNE3s", "submitButton", "i2VlO", "statusHeader", "Lnet/one97/paytm/vipcashback/view/CustomRadioGroup;", "zigsCJW", "Lnet/one97/paytm/vipcashback/view/CustomRadioGroup;", "status", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bv3FS extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView submitButton;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public View filterListView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Function2 mLister;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public TextView statusHeader;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ArrayList filters;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public TextView resetButton;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList statusOptions;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CustomFiltersList filterList;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public CustomRadioGroup status;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Integer mOfferType = 0;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Integer mStatus = 0;

    public static final void ncaY0ovd(BottomSheetDialog bottomSheetDialog, Bv3FS bv3FS, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(frameLayout);
        ViewParent parent = frameLayout.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout");
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setPeekHeight(frameLayout.getHeight());
        ((CoordinatorLayout) parent).getParent().requestLayout();
        FragmentActivity activity = bv3FS.getActivity();
        if (activity != null) {
            TextView textView = bv3FS.resetButton;
            TextView textView2 = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resetButton");
                textView = null;
            }
            if (textView != null) {
                textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(activity, Mp.LNd998w.color_00b9f5));
            }
            TextView textView3 = bv3FS.resetButton;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resetButton");
                textView3 = null;
            }
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Context contextRequireContext = bv3FS.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            int i10 = Mp.LNd998w.white;
            int i11 = Mp.LNd998w.color_00b9f5;
            textView3.setBackground(CommonMethods.Companion.dhljW(companion, contextRequireContext, i10, 0, 12.0f, 12.0f, 12.0f, 12.0f, 3, i11, 4, null));
            TextView textView4 = bv3FS.submitButton;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("submitButton");
                textView4 = null;
            }
            if (textView4 != null) {
                textView4.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(activity, i10));
            }
            TextView textView5 = bv3FS.submitButton;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("submitButton");
            } else {
                textView2 = textView5;
            }
            Context contextRequireContext2 = bv3FS.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            textView2.setBackground(CommonMethods.Companion.dhljW(companion, contextRequireContext2, i11, 0, 12.0f, 12.0f, 12.0f, 12.0f, 3, -1, 4, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        Window window = ((BottomSheetDialog) dialogInterface).getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    public static final void tGEOvI2(Bv3FS bv3FS, View view) {
        Application application;
        Integer num = bv3FS.mOfferType;
        int iZDWsfFRp = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.zDWsfFRp();
        String displayName = "";
        CustomFiltersList customFiltersList = null;
        CustomRadioGroup customRadioGroup = null;
        if (num != null && num.intValue() == iZDWsfFRp) {
            Function2 function2 = bv3FS.mLister;
            if (function2 != null) {
                CustomFiltersList customFiltersList2 = bv3FS.filterList;
                if (customFiltersList2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterList");
                    customFiltersList2 = null;
                }
                ArrayList<VoucherFilterItem> selectedFilter = customFiltersList2.getSelectedFilter();
                CustomRadioGroup customRadioGroup2 = bv3FS.status;
                if (customRadioGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("status");
                    customRadioGroup2 = null;
                }
                function2.invoke(selectedFilter, Integer.valueOf(customRadioGroup2.zDWsfFRp()));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("");
            CustomRadioGroup customRadioGroup3 = bv3FS.status;
            if (customRadioGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("status");
            } else {
                customRadioGroup = customRadioGroup3;
            }
            if (customRadioGroup.zDWsfFRp() == 1) {
                arrayList.add("Active");
            } else {
                arrayList.add("Expired");
            }
            bv3FS.zECWbFJ("my_vouchers", "apply_filter_clicked", arrayList);
        } else {
            ArrayList arrayList2 = new ArrayList();
            CustomFiltersList customFiltersList3 = bv3FS.filterList;
            if (customFiltersList3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterList");
                customFiltersList3 = null;
            }
            int size = customFiltersList3.getSelectedFilter().size();
            for (int i10 = 0; i10 < size; i10++) {
                if (StringsKt.isBlank(displayName)) {
                    CustomFiltersList customFiltersList4 = bv3FS.filterList;
                    if (customFiltersList4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterList");
                        customFiltersList4 = null;
                    }
                    displayName = customFiltersList4.getSelectedFilter().get(i10).getDisplayName();
                    Intrinsics.checkNotNull(displayName);
                } else {
                    CustomFiltersList customFiltersList5 = bv3FS.filterList;
                    if (customFiltersList5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterList");
                        customFiltersList5 = null;
                    }
                    displayName = displayName + "," + customFiltersList5.getSelectedFilter().get(i10).getDisplayName();
                }
            }
            if (!StringsKt.isBlank(displayName)) {
                arrayList2.add(displayName);
            }
            Integer num2 = bv3FS.mStatus;
            if (num2 != null && num2.intValue() == 1) {
                arrayList2.add("active");
            } else {
                arrayList2.add("expired");
            }
            FragmentActivity activity = bv3FS.getActivity();
            if (activity != null && (application = activity.getApplication()) != null) {
                CommonMethods.eszJ2B0a.sgCXktTD(application, "apply_filter_clicked", arrayList2);
            }
            Function2 function3 = bv3FS.mLister;
            if (function3 != null) {
                CustomFiltersList customFiltersList6 = bv3FS.filterList;
                if (customFiltersList6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterList");
                } else {
                    customFiltersList = customFiltersList6;
                }
                function3.invoke(customFiltersList.getSelectedFilter(), -1);
            }
        }
        bv3FS.dismissAllowingStateLoss();
    }

    public static final void yhZm6(Bv3FS bv3FS, View view) {
        Integer num = bv3FS.mOfferType;
        int iZDWsfFRp = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.zDWsfFRp();
        CustomFiltersList customFiltersList = null;
        if (num != null && num.intValue() == iZDWsfFRp) {
            CustomFiltersList customFiltersList2 = bv3FS.filterList;
            if (customFiltersList2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterList");
                customFiltersList2 = null;
            }
            customFiltersList2.aXYSYCVY();
            Function2 function2 = bv3FS.mLister;
            if (function2 != null) {
                CustomFiltersList customFiltersList3 = bv3FS.filterList;
                if (customFiltersList3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterList");
                } else {
                    customFiltersList = customFiltersList3;
                }
                function2.invoke(customFiltersList.getSelectedFilter(), 1);
            }
            bv3FS.dismissAllowingStateLoss();
            return;
        }
        CustomFiltersList customFiltersList4 = bv3FS.filterList;
        if (customFiltersList4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterList");
            customFiltersList4 = null;
        }
        customFiltersList4.aXYSYCVY();
        Function2 function3 = bv3FS.mLister;
        if (function3 != null) {
            CustomFiltersList customFiltersList5 = bv3FS.filterList;
            if (customFiltersList5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterList");
            } else {
                customFiltersList = customFiltersList5;
            }
            function3.invoke(customFiltersList.getSelectedFilter(), -1);
        }
        bv3FS.dismissAllowingStateLoss();
    }

    public static final void zQo6G(Bv3FS bv3FS, View view) {
        bv3FS.dismissAllowingStateLoss();
    }

    public final void awwDYus(int mStatus) {
        this.mStatus = Integer.valueOf(mStatus);
    }

    public final void eKMa02P(Function2 dismissListner) {
        Intrinsics.checkNotNullParameter(dismissListner, "dismissListner");
        this.mLister = dismissListner;
    }

    public final void kizXFy(ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.filters = items;
    }

    public final void nZA6mbkU(Integer mOfferType) {
        this.mOfferType = mOfferType;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        TextView textView;
        ArrayList arrayList;
        VoucherFilterItem voucherFilterItem;
        String id2;
        super.onActivityCreated(savedInstanceState);
        View view = this.filterListView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterListView");
            view = null;
        }
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.divider);
        View view2 = this.filterListView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterListView");
            view2 = null;
        }
        TextView textView2 = (TextView) view2.findViewById(Mp.W7Cnq5.categoryHeader);
        ArrayList arrayList2 = this.filters;
        if (arrayList2 != null) {
            Integer num = this.mOfferType;
            int iZDWsfFRp = Zp.RFQ3AA8.AAnYcst.eszJ2B0a.zDWsfFRp();
            if (num != null && num.intValue() == iZDWsfFRp) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (Intrinsics.areEqual(((Facets) obj).getField(), "category")) {
                        arrayList3.add(obj);
                    }
                }
                Facets facets = (Facets) arrayList3.get(0);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (Intrinsics.areEqual(((Facets) obj2).getField(), "status")) {
                        arrayList4.add(obj2);
                    }
                }
                Facets facets2 = (Facets) arrayList4.get(0);
                ArrayList<VoucherFilterItem> items = facets != null ? facets.getItems() : null;
                Intrinsics.checkNotNull(items, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.vipcashback.VoucherFilterItem>");
                ArrayList<VoucherFilterItem> items2 = facets2 != null ? facets2.getItems() : null;
                Intrinsics.checkNotNull(items2, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.vipcashback.VoucherFilterItem>");
                if ((items != null ? items.size() : 0) > 0) {
                    textView2.setText(facets != null ? facets.getDisplayName() : null);
                    CustomFiltersList customFiltersList = this.filterList;
                    if (customFiltersList == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterList");
                        customFiltersList = null;
                    }
                    customFiltersList.setVisibility(0);
                    TextView textView3 = this.statusHeader;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusHeader");
                        textView3 = null;
                    }
                    textView3.setVisibility(0);
                    CustomFiltersList customFiltersList2 = this.filterList;
                    if (customFiltersList2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterList");
                        customFiltersList2 = null;
                    }
                    customFiltersList2.eszJ2B0a(items);
                } else {
                    textView2.setText(facets2 != null ? facets2.getDisplayName() : null);
                    CustomFiltersList customFiltersList3 = this.filterList;
                    if (customFiltersList3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterList");
                        customFiltersList3 = null;
                    }
                    customFiltersList3.setVisibility(8);
                    TextView textView4 = this.statusHeader;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusHeader");
                        textView4 = null;
                    }
                    textView4.setVisibility(8);
                    viewFindViewById.setVisibility(8);
                }
                if ((items2 != null ? items2.size() : 0) > 0) {
                    CustomRadioGroup customRadioGroup = this.status;
                    if (customRadioGroup == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("status");
                        customRadioGroup = null;
                    }
                    customRadioGroup.aXYSYCVY(items2);
                    this.statusOptions = items2;
                    if (items2 != null) {
                        arrayList = new ArrayList();
                        for (Object obj3 : items2) {
                            if (((VoucherFilterItem) obj3).isSelected()) {
                                arrayList.add(obj3);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if ((arrayList != null ? arrayList.size() : 0) > 0) {
                        CustomRadioGroup customRadioGroup2 = this.status;
                        if (customRadioGroup2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("status");
                            customRadioGroup2 = null;
                        }
                        if (customRadioGroup2 != null) {
                            Integer numValueOf = (arrayList == null || (voucherFilterItem = (VoucherFilterItem) arrayList.get(0)) == null || (id2 = voucherFilterItem.getId()) == null) ? null : Integer.valueOf(Integer.parseInt(id2));
                            Intrinsics.checkNotNull(numValueOf);
                            customRadioGroup2.eLbhX59K(numValueOf.intValue());
                        }
                    } else {
                        CustomRadioGroup customRadioGroup3 = this.status;
                        if (customRadioGroup3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("status");
                            customRadioGroup3 = null;
                        }
                        if (customRadioGroup3 != null) {
                            customRadioGroup3.eLbhX59K(1);
                        }
                    }
                    TextView textView5 = this.statusHeader;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusHeader");
                        textView5 = null;
                    }
                    textView5.setText(facets2 != null ? facets2.getDisplayName() : null);
                } else {
                    TextView textView6 = this.statusHeader;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusHeader");
                        textView6 = null;
                    }
                    textView6.setVisibility(8);
                    CustomRadioGroup customRadioGroup4 = this.status;
                    if (customRadioGroup4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("status");
                        customRadioGroup4 = null;
                    }
                    customRadioGroup4.setVisibility(8);
                }
            } else {
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : arrayList2) {
                    if (Intrinsics.areEqual(((Facets) obj4).getField(), "category")) {
                        arrayList5.add(obj4);
                    }
                }
                Facets facets3 = (Facets) arrayList5.get(0);
                ArrayList<VoucherFilterItem> items3 = facets3 != null ? facets3.getItems() : null;
                Intrinsics.checkNotNull(items3, "null cannot be cast to non-null type java.util.ArrayList<net.one97.paytm.common.entity.vipcashback.VoucherFilterItem>");
                if ((items3 != null ? items3.size() : 0) > 0) {
                    textView2.setText(facets3 != null ? facets3.getDisplayName() : null);
                    CustomFiltersList customFiltersList4 = this.filterList;
                    if (customFiltersList4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterList");
                        customFiltersList4 = null;
                    }
                    customFiltersList4.setVisibility(0);
                    viewFindViewById.setVisibility(8);
                    TextView textView7 = this.statusHeader;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusHeader");
                        textView7 = null;
                    }
                    textView7.setVisibility(8);
                    CustomFiltersList customFiltersList5 = this.filterList;
                    if (customFiltersList5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterList");
                        customFiltersList5 = null;
                    }
                    customFiltersList5.eszJ2B0a(items3);
                } else {
                    CustomFiltersList customFiltersList6 = this.filterList;
                    if (customFiltersList6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("filterList");
                        customFiltersList6 = null;
                    }
                    customFiltersList6.setVisibility(8);
                    TextView textView8 = this.statusHeader;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusHeader");
                        textView8 = null;
                    }
                    textView8.setVisibility(8);
                    viewFindViewById.setVisibility(8);
                    TextView textView9 = this.statusHeader;
                    if (textView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusHeader");
                        textView9 = null;
                    }
                    textView9.setVisibility(8);
                    CustomRadioGroup customRadioGroup5 = this.status;
                    if (customRadioGroup5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("status");
                        customRadioGroup5 = null;
                    }
                    customRadioGroup5.setVisibility(8);
                }
            }
        }
        View view3 = this.filterListView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterListView");
            view3 = null;
        }
        ((ImageView) view3.findViewById(Mp.W7Cnq5.close)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                Bv3FS.zQo6G(this.njNibPNp, view4);
            }
        });
        TextView textView10 = this.resetButton;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resetButton");
            textView10 = null;
        }
        textView10.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                Bv3FS.yhZm6(this.njNibPNp, view4);
            }
        });
        TextView textView11 = this.submitButton;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("submitButton");
            textView = null;
        } else {
            textView = textView11;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.fragment.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                Bv3FS.tGEOvI2(this.njNibPNp, view4);
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
        lNd998w.osx7Pl0E(requireActivity().getCurrentFocus());
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        lNd998w.eLbhX59K(bottomSheetDialog);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.vipcashback.fragment.JQAVH
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Bv3FS.onCreateDialog$lambda$0(dialogInterface);
            }
        });
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.vipcashback.fragment.Lx1jI
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Bv3FS.ncaY0ovd(bottomSheetDialog, this, dialogInterface);
            }
        });
        ArrayList arrayList = new ArrayList();
        arrayList.add("");
        arrayList.add("my voucher");
        zECWbFJ("my_vouchers", "filter_clicked", arrayList);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(Mp.GU39Hcg.filter_bottom_sheet_fragment, (ViewGroup) null, false);
        this.filterListView = viewInflate;
        if (viewInflate != null) {
            return viewInflate;
        }
        Intrinsics.throwUninitializedPropertyAccessException("filterListView");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View view2 = this.filterListView;
        View view3 = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterListView");
            view2 = null;
        }
        this.filterList = (CustomFiltersList) view2.findViewById(Mp.W7Cnq5.filterList);
        View view4 = this.filterListView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterListView");
            view4 = null;
        }
        this.resetButton = (TextView) view4.findViewById(Mp.W7Cnq5.resetButton);
        View view5 = this.filterListView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterListView");
            view5 = null;
        }
        this.submitButton = (TextView) view5.findViewById(Mp.W7Cnq5.submitButton);
        View view6 = this.filterListView;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterListView");
            view6 = null;
        }
        this.statusHeader = (TextView) view6.findViewById(Mp.W7Cnq5.statusHeader);
        View view7 = this.filterListView;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterListView");
            view7 = null;
        }
        this.status = (CustomRadioGroup) view7.findViewById(Mp.W7Cnq5.status);
        View view8 = this.filterListView;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterListView");
        } else {
            view3 = view8;
        }
        ImageView imageView = (ImageView) view3.findViewById(Mp.W7Cnq5.close);
        if (imageView != null) {
            imageView.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(imageView.getContext(), Mp.LNd998w.color_444444));
        }
    }

    public final void zECWbFJ(String category, String action, ArrayList eventLabels) {
        Context context;
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        if (!commonUtility.akPTh9t() || (context = getContext()) == null || context.getApplicationContext() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(eventLabels);
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().sendNewCustomGTMEventsWithMultipleLabel(getContext(), category, action, arrayList, "", "/merchant-vouchers/vouchers-listing", commonUtility.bzHsCEa());
    }
}
