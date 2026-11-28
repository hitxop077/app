package net.one97.paytm.passbook.uthdetails;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0007\u0018\u0000 52\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000b2 \b\u0002\u0010\u001e\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u001cj\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$R$\u0010*\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010$R:\u00101\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u001cj\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u0001`\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lnet/one97/paytm/passbook/uthdetails/ZKBAd;", "Lnet/one97/paytm/passbook/base/RFQ3AA8;", "<init>", "()V", "Landroid/content/DialogInterface;", "dialog", "", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "eventAction", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "zQo6G", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "", TooltipItemAddressModel.TYPE_ITEM, "tGEOvI2", "(Ljava/lang/Object;)V", "njNibPNp", "Ljava/lang/Object;", "getMCstOrderItem", "()Ljava/lang/Object;", "nZA6mbkU", "mCstOrderItem", "vo5p9AUA", "Ljava/util/ArrayList;", "getMPulselabels", "()Ljava/util/ArrayList;", "awwDYus", "(Ljava/util/ArrayList;)V", "mPulselabels", "gmzPK", "Ljava/lang/String;", "mPassbookType", "zYD7SXW6", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZKBAd extends net.one97.paytm.passbook.base.RFQ3AA8 {
    public static Intent fdmP9GD;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String mPassbookType = "";

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Object mCstOrderItem;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ArrayList mPulselabels;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements MY3jR {
        public final /* synthetic */ ZKBAd aXYSYCVY;
        public final /* synthetic */ View eszJ2B0a;

        public AAnYcst(View view, ZKBAd zKBAd) {
            this.eszJ2B0a = view;
            this.aXYSYCVY = zKBAd;
        }

        @Override // net.one97.paytm.passbook.uthdetails.MY3jR
        public void aXYSYCVY(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            ((AppCompatTextView) this.eszJ2B0a.findViewById(net.one97.paytm.passbook.U080F.title)).setText(title);
        }

        @Override // net.one97.paytm.passbook.uthdetails.MY3jR
        public void eLbhX59K(String eventAction, ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(eventAction, "eventAction");
            this.aXYSYCVY.zQo6G(eventAction, arrayList);
        }

        @Override // net.one97.paytm.passbook.uthdetails.MY3jR
        public void eszJ2B0a(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.aXYSYCVY.mPassbookType = type;
        }

        @Override // net.one97.paytm.passbook.uthdetails.MY3jR
        public void ivfTYNl(Object item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.aXYSYCVY.nZA6mbkU(item);
        }

        @Override // net.one97.paytm.passbook.uthdetails.MY3jR
        public void zDWsfFRp(ArrayList arrayList) {
            this.aXYSYCVY.awwDYus(arrayList);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.uthdetails.ZKBAd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Intent intent) {
            ZKBAd.fdmP9GD = intent;
        }

        public final ZKBAd eszJ2B0a(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            ZKBAd zKBAd = new ZKBAd();
            ZKBAd.INSTANCE.aXYSYCVY(intent);
            return zKBAd;
        }

        public Companion() {
        }
    }

    public static final void eKMa02P(ZKBAd zKBAd, View view) {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        if (!xbU7b.sMxPLer() || zKBAd.getActivity() == null) {
            zKBAd.tGEOvI2(zKBAd.mCstOrderItem);
        } else {
            net.one97.paytm.passbook.AAnYcst.aXYSYCVY().fireDeeplink(xbU7b.aXYSYCVY(), zKBAd.getActivity());
        }
    }

    public static final void kizXFy(ZKBAd zKBAd, View view) {
        zKBAd.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ncaY0ovd(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setHideable(true);
        }
    }

    public static /* synthetic */ void yhZm6(ZKBAd zKBAd, String str, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = zKBAd.mPulselabels;
        }
        zKBAd.zQo6G(str, arrayList);
    }

    public final void awwDYus(ArrayList arrayList) {
        this.mPulselabels = arrayList;
    }

    public final void nZA6mbkU(Object obj) {
        this.mCstOrderItem = obj;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.passbook.uthdetails.GMtmhHQ
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ZKBAd.ncaY0ovd(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(net.one97.paytm.passbook.VI3TfJlk.pass_uth_detail_bottom_sheet, container, false);
        getChildFragmentManager().rtsRj().oyaOvpOs(net.one97.paytm.passbook.U080F.detailsV3FragmentBottomSheet, TransactionDetailsV2Fragment.Companion.aXYSYCVY(TransactionDetailsV2Fragment.INSTANCE, fdmP9GD, null, new AAnYcst(viewInflate, this), 2, null)).zPJpxWz();
        ((AppCompatImageView) viewInflate.findViewById(net.one97.paytm.passbook.U080F.close_icon)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthdetails.AliKj1I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZKBAd.kizXFy(this.njNibPNp, view);
            }
        });
        ((ConstraintLayout) viewInflate.findViewById(net.one97.paytm.passbook.U080F.stillNeedHelpLayout)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.passbook.uthdetails.ItX6BnZf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ZKBAd.eKMa02P(this.njNibPNp, view);
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        yhZm6(this, "pb_sheet_closed", null, 2, null);
    }

    @Override // net.one97.paytm.passbook.base.RFQ3AA8, androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            androidx.fragment.app.UvR31Td uvR31TdRtsRj = manager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(this, tag);
            uvR31TdRtsRj.qLLw0g();
        } catch (IllegalStateException e10) {
            Toast.makeText(getContext(), String.valueOf(e10.getMessage()), 1).show();
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final void zQo6G(String eventAction, ArrayList labels) {
        net.one97.paytm.passbook.utility.CuakH3s9.eszJ2B0a.eszJ2B0a(getContext(), "uth_passbook", eventAction, labels, null, "/uth_passbook_details_cst", (64 & 64) != 0 ? net.one97.paytm.passbook.utility.BgOcqi.eszJ2B0a.ivfTYNl().value : null);
    }

    public final void tGEOvI2(Object item) {
        if (item != null) {
            dismissAllowingStateLoss();
            String string = new Gson().toJson(item).toString();
            net.one97.paytm.passbook.MY3jR mY3jRAXYSYCVY = net.one97.paytm.passbook.AAnYcst.aXYSYCVY();
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, YiyAhAFssd.PaUgBJwOSry);
            mY3jRAXYSYCVY.openCSTOrderIssueUsingCstPojo((AppCompatActivity) activity, string);
            yhZm6(this, "still_need_help_clicked", null, 2, null);
        }
    }
}
