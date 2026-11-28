package net.one97.paytm.postpaymentsdk.view.fragments;

import Zk.PPSOverFlowMenuConfig;
import Zk.PpsActionMenuCTAConfig;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import net.one97.storefront.client.menusheet.fragment.SFMenuFragment;
import net.one97.storefront.client.menusheet.model.SFActionModel;
import net.one97.storefront.client.menusheet.model.SFMenuModel;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\r\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/fragments/PNhZ1c;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "", "getIntentData", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onStart", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onDestroy", "onDetach", "closeBottomSheet", "oBgel", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "njNibPNp", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "postUiModel", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "vo5p9AUA", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "eventViewModel", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "gmzPK", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "zYD7SXW6", "Lnet/one97/storefront/client/menusheet/model/SFMenuModel;", "sfMenuModel", "xINpNt2d", "Landroid/content/Context;", "mContext", "fdmP9GD", "MY3jR", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PNhZ1c extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel postUiModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel eventViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public SFMenuModel sfMenuModel;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;
    public static final String pz7TsV = "POST_UI_MODEL";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.postpaymentsdk.view.fragments.PNhZ1c$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PNhZ1c eszJ2B0a(SFMenuModel sfMenuModel, PostPaymentTransactionUIDataModel data) {
            Intrinsics.checkNotNullParameter(sfMenuModel, "sfMenuModel");
            Intrinsics.checkNotNullParameter(data, "data");
            PNhZ1c pNhZ1c = new PNhZ1c();
            Bundle bundle = new Bundle();
            bundle.putParcelable("arg_menu_model", sfMenuModel);
            bundle.putParcelable(PNhZ1c.pz7TsV, data);
            pNhZ1c.setArguments(bundle);
            return pNhZ1c;
        }

        public Companion() {
        }
    }

    private final void getIntentData() throws wndzh.MY3jR {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.postUiModel = (PostPaymentTransactionUIDataModel) arguments.getParcelable(pz7TsV);
            Bundle arguments2 = getArguments();
            this.sfMenuModel = arguments2 != null ? (SFMenuModel) arguments2.getParcelable("arg_menu_model") : null;
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                PostPaymentAnalyticsViewModel.vZ7b2(postPaymentAnalyticsViewModel, getContext(), PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_ACTION_MENU_BS, "Three Dot Action Menu Opened", null, null, this.postUiModel, 48, null);
            }
        }
    }

    public static final void oXxpXY(PNhZ1c pNhZ1c, BottomSheetDialog bottomSheetDialog, DialogInterface dialogInterface) {
        if (pNhZ1c.isAdded()) {
            Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
            FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
            if (frameLayout != null) {
                if (pNhZ1c.getContext() != null) {
                    frameLayout.setBackgroundColor(p205gl.O5Z56VT6.cn2fu());
                }
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setFitToContents(true);
                bottomSheetBehaviorFrom.setHideable(true);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                bottomSheetBehaviorFrom.setDraggable(true);
                pNhZ1c.setCancelable(true);
            }
            bottomSheetDialog.setCanceledOnTouchOutside(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0189  */
    /* JADX WARN: Code duplicated, block: B:110:0x018f  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:87:0x013d  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public static final Unit zECWbFJ(PNhZ1c pNhZ1c, FragmentActivity fragmentActivity, Ref.ObjectRef objectRef, SFActionModel sFActionModel) {
        PPSOverFlowMenuConfig pPSOverFlowMenuConfig;
        IPostPaymentListener ppsListener;
        List<PpsActionMenuCTAConfig> options;
        Iterator<T> it2;
        Object next;
        PpsActionMenuCTAConfig ppsActionMenuCTAConfig;
        String deeplink;
        String deeplink2;
        IPostPaymentListener ppsListener2;
        List<PpsActionMenuCTAConfig> options2;
        Object next2;
        String deeplink3;
        IPostPaymentListener ppsListener3;
        List<PpsActionMenuCTAConfig> options3;
        Object next3;
        ArrayList<SFActionModel> actionModelList;
        sFActionModel.getMeta();
        SFMenuModel sFMenuModel = pNhZ1c.sfMenuModel;
        int i10 = -1;
        if (sFMenuModel != null && (actionModelList = sFMenuModel.getActionModelList()) != null) {
            Iterator<SFActionModel> it3 = actionModelList.iterator();
            int i11 = 0;
            while (it3.hasNext()) {
                if (Intrinsics.areEqual(it3.next().getMeta(), sFActionModel.getMeta())) {
                    i10 = i11;
                    break;
                }
                i11++;
            }
        }
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = pNhZ1c.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            postPaymentAnalyticsViewModel.nuVNgEgU(fragmentActivity, pNhZ1c.postUiModel, i10);
        }
        String meta = sFActionModel.getMeta();
        String string = null;
        Context context = null;
        Context context2 = null;
        string = null;
        string = null;
        string = null;
        if (meta == null) {
            pPSOverFlowMenuConfig = (PPSOverFlowMenuConfig) objectRef.element;
            if (pPSOverFlowMenuConfig != null && (options = pPSOverFlowMenuConfig.getOptions()) != null) {
                it2 = options.iterator();
                do {
                    if (it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((PpsActionMenuCTAConfig) next).getType(), sFActionModel.getMeta()));
                ppsActionMenuCTAConfig = (PpsActionMenuCTAConfig) next;
                if (ppsActionMenuCTAConfig != null && (deeplink = ppsActionMenuCTAConfig.getDeeplink()) != null) {
                    string = deeplink.toString();
                }
            }
            if (string != null && net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.n40GqHTQ(string) && PostPaymentAppCommunicator.INSTANCE != null && (ppsListener = PostPaymentAppCommunicator.getPpsListener()) != null) {
                ppsListener.checkDeepLinking(fragmentActivity, string);
            }
            pNhZ1c.closeBottomSheet();
        } else {
            int iHashCode = meta.hashCode();
            if (iHashCode != -1762784401) {
                if (iHashCode != -549450392) {
                    if (iHashCode == 1835777711 && meta.equals(PostPaymentConstants.ACTION_MENU_CLOSE_CTA_TAG)) {
                        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel2 = pNhZ1c.analyticsViewModel;
                        if (postPaymentAnalyticsViewModel2 != null) {
                            postPaymentAnalyticsViewModel2.lfkSI(fragmentActivity, pNhZ1c.postUiModel);
                        }
                        pNhZ1c.closeBottomSheet();
                    } else {
                        pPSOverFlowMenuConfig = (PPSOverFlowMenuConfig) objectRef.element;
                        if (pPSOverFlowMenuConfig != null) {
                            it2 = options.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (!Intrinsics.areEqual(((PpsActionMenuCTAConfig) next).getType(), sFActionModel.getMeta()));
                            ppsActionMenuCTAConfig = (PpsActionMenuCTAConfig) next;
                            if (ppsActionMenuCTAConfig != null) {
                                string = deeplink.toString();
                            }
                        }
                        if (string != null) {
                            ppsListener.checkDeepLinking(fragmentActivity, string);
                        }
                        pNhZ1c.closeBottomSheet();
                    }
                } else if (meta.equals(PostPaymentConstants.ACTION_MENU_HELP_CTA_TAG)) {
                    PPSOverFlowMenuConfig pPSOverFlowMenuConfig2 = (PPSOverFlowMenuConfig) objectRef.element;
                    if (pPSOverFlowMenuConfig2 == null || (options3 = pPSOverFlowMenuConfig2.getOptions()) == null) {
                        deeplink3 = null;
                    } else {
                        Iterator<T> it4 = options3.iterator();
                        do {
                            if (!it4.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it4.next();
                        } while (!Intrinsics.areEqual(((PpsActionMenuCTAConfig) next3).getType(), PostPaymentConstants.ACTION_MENU_HELP_CTA_TAG));
                        PpsActionMenuCTAConfig ppsActionMenuCTAConfig2 = (PpsActionMenuCTAConfig) next3;
                        if (ppsActionMenuCTAConfig2 != null) {
                            deeplink3 = ppsActionMenuCTAConfig2.getDeeplink();
                        } else {
                            deeplink3 = null;
                        }
                    }
                    String strValueOf = String.valueOf(deeplink3);
                    if (net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.n40GqHTQ(strValueOf)) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = pNhZ1c.postUiModel;
                        String txnId = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnId() : null;
                        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = pNhZ1c.postUiModel;
                        String str = String.format(strValueOf, Arrays.copyOf(new Object[]{txnId, postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getTimeStamp() : null}, 2));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        if (PostPaymentAppCommunicator.INSTANCE != null && (ppsListener3 = PostPaymentAppCommunicator.getPpsListener()) != null) {
                            Context context3 = pNhZ1c.mContext;
                            if (context3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            } else {
                                context = context3;
                            }
                            ppsListener3.checkDeepLinking(context, str);
                        }
                    }
                    pNhZ1c.closeBottomSheet();
                } else {
                    pPSOverFlowMenuConfig = (PPSOverFlowMenuConfig) objectRef.element;
                    if (pPSOverFlowMenuConfig != null) {
                        it2 = options.iterator();
                        do {
                            if (it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!Intrinsics.areEqual(((PpsActionMenuCTAConfig) next).getType(), sFActionModel.getMeta()));
                        ppsActionMenuCTAConfig = (PpsActionMenuCTAConfig) next;
                        if (ppsActionMenuCTAConfig != null) {
                            string = deeplink.toString();
                        }
                    }
                    if (string != null) {
                        ppsListener.checkDeepLinking(fragmentActivity, string);
                    }
                    pNhZ1c.closeBottomSheet();
                }
            } else if (meta.equals(PostPaymentConstants.ACTION_MENU_VIEW_DETIALS_CTA_TAG)) {
                PPSOverFlowMenuConfig pPSOverFlowMenuConfig3 = (PPSOverFlowMenuConfig) objectRef.element;
                if (pPSOverFlowMenuConfig3 == null || (options2 = pPSOverFlowMenuConfig3.getOptions()) == null) {
                    deeplink2 = null;
                } else {
                    Iterator<T> it5 = options2.iterator();
                    do {
                        if (!it5.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it5.next();
                    } while (!Intrinsics.areEqual(((PpsActionMenuCTAConfig) next2).getType(), PostPaymentConstants.ACTION_MENU_VIEW_DETIALS_CTA_TAG));
                    PpsActionMenuCTAConfig ppsActionMenuCTAConfig3 = (PpsActionMenuCTAConfig) next2;
                    if (ppsActionMenuCTAConfig3 != null) {
                        deeplink2 = ppsActionMenuCTAConfig3.getDeeplink();
                    } else {
                        deeplink2 = null;
                    }
                }
                String strValueOf2 = String.valueOf(deeplink2);
                if (net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.n40GqHTQ(strValueOf2)) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = pNhZ1c.postUiModel;
                    String txnId2 = postPaymentTransactionUIDataModel3 != null ? postPaymentTransactionUIDataModel3.getTxnId() : null;
                    PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel4 = pNhZ1c.postUiModel;
                    String str2 = String.format(strValueOf2, Arrays.copyOf(new Object[]{txnId2, postPaymentTransactionUIDataModel4 != null ? postPaymentTransactionUIDataModel4.getTimeStamp() : null}, 2));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    if (PostPaymentAppCommunicator.INSTANCE != null && (ppsListener2 = PostPaymentAppCommunicator.getPpsListener()) != null) {
                        Context context4 = pNhZ1c.mContext;
                        if (context4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        } else {
                            context2 = context4;
                        }
                        ppsListener2.checkDeepLinking(context2, str2);
                    }
                }
                pNhZ1c.closeBottomSheet();
            } else {
                pPSOverFlowMenuConfig = (PPSOverFlowMenuConfig) objectRef.element;
                if (pPSOverFlowMenuConfig != null) {
                    it2 = options.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((PpsActionMenuCTAConfig) next).getType(), sFActionModel.getMeta()));
                    ppsActionMenuCTAConfig = (PpsActionMenuCTAConfig) next;
                    if (ppsActionMenuCTAConfig != null) {
                        string = deeplink.toString();
                    }
                }
                if (string != null) {
                    ppsListener.checkDeepLinking(fragmentActivity, string);
                }
                pNhZ1c.closeBottomSheet();
            }
        }
        return Unit.INSTANCE;
    }

    public final void closeBottomSheet() {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.showBottomActionMenuSheet(false);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, Zk.W7Cnq5] */
    public final void oBgel() throws wndzh.MY3jR {
        try {
            final FragmentActivity activity = getActivity();
            if (activity != null) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = Wk.MY3jR.eszJ2B0a.gA0EO();
                SFMenuModel sFMenuModel = this.sfMenuModel;
                if (sFMenuModel != null) {
                    SFMenuFragment.Companion companion = SFMenuFragment.INSTANCE;
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    androidx.lifecycle.AfGFIA afGFIAOpenMenuFragment = companion.openMenuFragment(activity, childFragmentManager, Sk.N1vNRFSd.bs_container, sFMenuModel);
                    if (afGFIAOpenMenuFragment != null) {
                        afGFIAOpenMenuFragment.observe(activity, new AAnYcst(new Function1() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.FtRxP0tp
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PNhZ1c.zECWbFJ(this.njNibPNp, activity, objectRef, (SFActionModel) obj);
                            }
                        }));
                    }
                }
            }
        } catch (Exception e10) {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                PostPaymentAnalyticsViewModel.vZ7b2(postPaymentAnalyticsViewModel, getContext(), PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_ACTION_MENU_BS, "Exception in opening Three Dot Action Menu:" + e10.getLocalizedMessage(), null, null, this.postUiModel, 48, null);
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.mContext = context;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.eventViewModel = (PostPaymentEventSharedViewModel) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity).eszJ2B0a(PostPaymentEventSharedViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.analyticsViewModel = (PostPaymentAnalyticsViewModel) new androidx.lifecycle.KpPYc30(fragmentActivityRequireActivity2).eszJ2B0a(PostPaymentAnalyticsViewModel.class);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) throws wndzh.MY3jR {
        super.onCreate(savedInstanceState);
        getIntentData();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.postpaymentsdk.view.fragments.KpPYc30
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                PNhZ1c.oXxpXY(this.eszJ2B0a, bottomSheetDialog, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(Sk.XbU7b.layout_three_dot_bs_fragment, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws wndzh.MY3jR {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view.setBackgroundColor(p205gl.O5Z56VT6.cn2fu());
        oBgel();
    }
}
