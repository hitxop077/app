package p328kl;

import Tk.NUIvmoc;
import Tk.SFMiYa;
import Tk.U080F;
import Tk.VVpVRy;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.util.CllibSdkUtils;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentInstrumentTypes;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentBottomLogoType;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.ItX6BnZf;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.view.custom.Ln4GY;
import net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardRevampView;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.client.internal.SfDiffCallback;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 extends SFRVHybridAdapter {
    public static final LNd998w kEFka3 = new LNd998w(null);
    public static final int nhkrxQ = 8;
    public int bBHqyf;
    public int cOkM2;
    public int ca3iT;
    public NUIvmoc dNE3s;
    public VVpVRy fdmP9GD;
    public Tk.GU39Hcg gmzPK;
    public int i2VlO;
    public SFMiYa lw3QOa;
    public ArrayList njNibPNp;
    public PostPaymentTransactionUIDataModel pz7TsV;
    public Tk.HicDZW qLTwSRg;
    public Tk.Lx1jI sRtu3PUY;
    public RecyclerView vo5p9AUA;
    public Tk.Bv3FS vskcqLTQ;
    public PostPaymentAnalyticsViewModel xINpNt2d;
    public int xnFvJEz;
    public U080F ytgMq;
    public PostPaymentEventSharedViewModel zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends SFBaseViewHolder {
        public final Tk.GU39Hcg njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(RFQ3AA8 rfq3aa8, Tk.GU39Hcg binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            this.vo5p9AUA.aNB31q();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements B7.RFQ3AA8 {
        public Bv3FS() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ImageView imageView;
            ImageView imageView2;
            Tk.GU39Hcg gU39Hcg = RFQ3AA8.this.gmzPK;
            if (gU39Hcg != null && (imageView2 = gU39Hcg.gmzPK) != null) {
                imageView2.setImageDrawable(drawable);
            }
            Tk.GU39Hcg gU39Hcg2 = RFQ3AA8.this.gmzPK;
            if (gU39Hcg2 == null || (imageView = gU39Hcg2.gmzPK) == null) {
                return;
            }
            p236hl.MY3jR.eszJ2B0a.qLLw0g(imageView);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ImageView imageView;
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = RFQ3AA8.this.pz7TsV;
            if (postPaymentTransactionUIDataModel != null) {
                postPaymentTransactionUIDataModel.getPspName();
            }
            Tk.GU39Hcg gU39Hcg = RFQ3AA8.this.gmzPK;
            if (gU39Hcg == null || (imageView = gU39Hcg.gmzPK) == null) {
                return;
            }
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(imageView);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class GU39Hcg extends SFBaseViewHolder {
        public final SFMiYa njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(RFQ3AA8 rfq3aa8, SFMiYa binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.vo5p9AUA.zYD7SXW6;
            if (postPaymentEventSharedViewModel != null) {
                this.njNibPNp.gmzPK.setEventViewModel(postPaymentEventSharedViewModel);
            }
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.vo5p9AUA.xINpNt2d;
            if (postPaymentAnalyticsViewModel != null) {
                this.njNibPNp.gmzPK.setAnalyticsViewModel(postPaymentAnalyticsViewModel);
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.vo5p9AUA.pz7TsV;
            if (postPaymentTransactionUIDataModel != null) {
                this.njNibPNp.gmzPK.setData(postPaymentTransactionUIDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class HicDZW extends SFBaseViewHolder {
        public final VVpVRy njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(RFQ3AA8 rfq3aa8, VVpVRy binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.vo5p9AUA.zYD7SXW6;
            if (postPaymentEventSharedViewModel != null) {
                this.njNibPNp.gmzPK.setEventViewModel(postPaymentEventSharedViewModel);
            }
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.vo5p9AUA.xINpNt2d;
            if (postPaymentAnalyticsViewModel != null) {
                this.njNibPNp.gmzPK.setAnalyticsViewModel(postPaymentAnalyticsViewModel);
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.vo5p9AUA.pz7TsV;
            if (postPaymentTransactionUIDataModel != null) {
                this.njNibPNp.gmzPK.setData(postPaymentTransactionUIDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class JQAVH extends SFBaseViewHolder {
        public final U080F njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(RFQ3AA8 rfq3aa8, U080F binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.vo5p9AUA.zYD7SXW6;
            if (postPaymentEventSharedViewModel != null) {
                this.njNibPNp.gmzPK.setEventViewModel(postPaymentEventSharedViewModel);
            }
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.vo5p9AUA.xINpNt2d;
            if (postPaymentAnalyticsViewModel != null) {
                this.njNibPNp.gmzPK.setAnalyticsViewModel(postPaymentAnalyticsViewModel);
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.vo5p9AUA.pz7TsV;
            if (postPaymentTransactionUIDataModel != null) {
                this.njNibPNp.gmzPK.setData(postPaymentTransactionUIDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Lx1jI extends SFBaseViewHolder {
        public final NUIvmoc njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(RFQ3AA8 rfq3aa8, NUIvmoc binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.vo5p9AUA.pz7TsV;
            if (postPaymentTransactionUIDataModel != null) {
                this.njNibPNp.gmzPK.setData(postPaymentTransactionUIDataModel);
            }
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.vo5p9AUA.zYD7SXW6;
            if (postPaymentEventSharedViewModel != null) {
                this.njNibPNp.gmzPK.setSharedViewModel(postPaymentEventSharedViewModel);
            }
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.vo5p9AUA.xINpNt2d;
            if (postPaymentAnalyticsViewModel != null) {
                this.njNibPNp.gmzPK.setAnalyticsViewModel(postPaymentAnalyticsViewModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SfDiffCallback {
        @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
        public boolean areContentsTheSame(Object oldItem, Object newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if ((oldItem instanceof View) && (newItem instanceof View)) {
                View view = (View) oldItem;
                if (Intrinsics.areEqual(view.getType(), "custom")) {
                    View view2 = (View) newItem;
                    if (Intrinsics.areEqual("custom", view2.getType())) {
                        HashMap<Object, Object> stateMap = view.getStateMap();
                        HashMap<Object, Object> stateMap2 = view2.getStateMap();
                        Objects.toString(stateMap);
                        Objects.toString(stateMap2);
                        HashMap<Object, Object> stateMap3 = view.getStateMap();
                        Object obj = stateMap3 != null ? stateMap3.get("TXNSTATUS") : null;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.postpaymentsdk.model.enum.TransactionStatus");
                        TransactionStatus transactionStatus = (TransactionStatus) obj;
                        HashMap<Object, Object> stateMap4 = view2.getStateMap();
                        Object obj2 = stateMap4 != null ? stateMap4.get("TXNSTATUS") : null;
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type net.one97.paytm.postpaymentsdk.model.enum.TransactionStatus");
                        TransactionStatus transactionStatus2 = (TransactionStatus) obj2;
                        HashMap<Object, Object> stateMap5 = view.getStateMap();
                        Integer num = (Integer) (stateMap5 != null ? stateMap5.get(PostPaymentConstants.KEY_CTASIZE) : null);
                        HashMap<Object, Object> stateMap6 = view2.getStateMap();
                        Integer num2 = (Integer) (stateMap6 != null ? stateMap6.get(PostPaymentConstants.KEY_CTASIZE) : null);
                        if (transactionStatus.equals(transactionStatus2) && Intrinsics.areEqual(num, num2)) {
                            return true;
                        }
                        Properties properties = view.getProperties();
                        if (properties != null) {
                            properties.getCustomType();
                        }
                        HashMap<Object, Object> stateMap7 = view.getStateMap();
                        Object obj3 = stateMap7 != null ? stateMap7.get("TXNSTATUS") : null;
                        view2.getProperties().getCustomType();
                        HashMap<Object, Object> stateMap8 = view2.getStateMap();
                        Object obj4 = stateMap8 != null ? stateMap8.get("TXNSTATUS") : null;
                        HashMap<Object, Object> stateMap9 = view.getStateMap();
                        Object obj5 = stateMap9 != null ? stateMap9.get(PostPaymentConstants.KEY_CTASIZE) : null;
                        HashMap<Object, Object> stateMap10 = view2.getStateMap();
                        Object obj6 = stateMap10 != null ? stateMap10.get(PostPaymentConstants.KEY_CTASIZE) : null;
                        Objects.toString(obj3);
                        Objects.toString(obj4);
                        Objects.toString(obj5);
                        Objects.toString(obj6);
                        return false;
                    }
                }
            }
            return super.areContentsTheSame(oldItem, newItem);
        }

        @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
        public boolean areItemsTheSame(Object oldItem, Object newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if ((oldItem instanceof View) && (newItem instanceof View)) {
                View view = (View) oldItem;
                if (Intrinsics.areEqual(view.getType(), "custom")) {
                    View view2 = (View) newItem;
                    if (Intrinsics.areEqual(view2.getType(), "custom")) {
                        HashMap<Object, Object> stateMap = view.getStateMap();
                        Object obj = stateMap != null ? stateMap.get("TXNSTATUS") : null;
                        HashMap<Object, Object> stateMap2 = view2.getStateMap();
                        boolean zAreEqual = Intrinsics.areEqual(obj, stateMap2 != null ? stateMap2.get("TXNSTATUS") : null);
                        Properties properties = view.getProperties();
                        if (properties != null) {
                            properties.getCustomType();
                        }
                        HashMap<Object, Object> stateMap3 = view.getStateMap();
                        Object obj2 = stateMap3 != null ? stateMap3.get("TXNSTATUS") : null;
                        view2.getProperties().getCustomType();
                        HashMap<Object, Object> stateMap4 = view2.getStateMap();
                        Object obj3 = stateMap4 != null ? stateMap4.get("TXNSTATUS") : null;
                        Objects.toString(obj2);
                        Objects.toString(obj3);
                        return zAreEqual;
                    }
                }
            }
            return super.areItemsTheSame(oldItem, newItem);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends SFBaseViewHolder {
        public final android.view.View njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(RFQ3AA8 rfq3aa8, android.view.View v10) {
            super(v10);
            Intrinsics.checkNotNullParameter(v10, "v");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = v10;
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            try {
                this.njNibPNp.setLayoutParams(new ViewGroup.LayoutParams(-1, view != null ? view.getMaxItemsShown() : 0));
            } catch (Exception unused) {
                p236hl.MY3jR.eszJ2B0a.osx7Pl0E(this.njNibPNp, view != null ? view.getMaxItemsShown() : 0);
                this.njNibPNp.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: kl.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C1498RFQ3AA8 extends SFBaseViewHolder {
        public final Tk.HicDZW njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1498RFQ3AA8(RFQ3AA8 rfq3aa8, Tk.HicDZW binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.vo5p9AUA.zYD7SXW6;
            if (postPaymentEventSharedViewModel != null) {
                postPaymentEventSharedViewModel.updateScratchPluginState$PaytmPps_release(true);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends SFBaseViewHolder {
        public final Tk.Lx1jI njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(RFQ3AA8 rfq3aa8, Tk.Lx1jI binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.vo5p9AUA.zYD7SXW6;
            if (postPaymentEventSharedViewModel != null) {
                this.njNibPNp.gmzPK.setEventViewModel(postPaymentEventSharedViewModel);
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.vo5p9AUA.pz7TsV;
            if (postPaymentTransactionUIDataModel != null) {
                this.njNibPNp.gmzPK.setData(postPaymentTransactionUIDataModel);
            }
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = this.vo5p9AUA.xINpNt2d;
            if (postPaymentAnalyticsViewModel != null) {
                this.njNibPNp.gmzPK.setAnalyticsViewModel(postPaymentAnalyticsViewModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b extends SFBaseViewHolder {
        public final Tk.Bv3FS njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(RFQ3AA8 rfq3aa8, Tk.Bv3FS binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.vo5p9AUA = rfq3aa8;
            this.njNibPNp = binding;
        }

        @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
        public void doBinding(View view) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.vo5p9AUA.zYD7SXW6;
            if (postPaymentEventSharedViewModel != null) {
                this.njNibPNp.gmzPK.setEventViewModel(postPaymentEventSharedViewModel);
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.vo5p9AUA.pz7TsV;
            if (postPaymentTransactionUIDataModel != null) {
                this.njNibPNp.gmzPK.setData(postPaymentTransactionUIDataModel);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(ArrayList listOfViews) {
        super(new MY3jR());
        Intrinsics.checkNotNullParameter(listOfViews, "listOfViews");
        this.njNibPNp = listOfViews;
        this.ca3iT = 8;
        this.bBHqyf = 100;
        this.xnFvJEz = 16;
        this.cOkM2 = 16;
        listOfViews.size();
        Iterator it2 = this.njNibPNp.iterator();
        while (it2.hasNext()) {
            ((View) it2.next()).getViewItemsType();
        }
        Objects.toString(Unit.INSTANCE);
    }

    public static final void fk0tr(RFQ3AA8 rfq3aa8, ArrayList arrayList) {
        ArrayList arrayList2 = rfq3aa8.njNibPNp;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        ArrayList arrayList3 = rfq3aa8.njNibPNp;
        if (arrayList3 != null) {
            arrayList3.addAll(arrayList);
        }
        rfq3aa8.jNLC3lHE();
    }

    public static final void kOOHmYh(RFQ3AA8 rfq3aa8) {
        RecyclerView recyclerView = rfq3aa8.vo5p9AUA;
        int measuredHeight = rfq3aa8.i2VlO - ((recyclerView != null ? recyclerView.getMeasuredHeight() : 0) + rfq3aa8.zigsCJW);
        rfq3aa8.njNibPNp.size();
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = rfq3aa8.pz7TsV;
        Objects.toString(postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null);
        if (measuredHeight >= 1) {
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = rfq3aa8.pz7TsV;
            if ((postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getTxnStatus() : null) == TransactionStatus.PROCESSING) {
                rfq3aa8.njNibPNp.size();
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = rfq3aa8.pz7TsV;
                Objects.toString(postPaymentTransactionUIDataModel3 != null ? postPaymentTransactionUIDataModel3.getTxnStatus() : null);
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = rfq3aa8.zYD7SXW6;
                if (postPaymentEventSharedViewModel != null) {
                    postPaymentEventSharedViewModel.updateBottomLogoVisibility$PaytmPps_release(true);
                    return;
                }
                return;
            }
        }
        rfq3aa8.njNibPNp.size();
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel4 = rfq3aa8.pz7TsV;
        Objects.toString(postPaymentTransactionUIDataModel4 != null ? postPaymentTransactionUIDataModel4.getTxnStatus() : null);
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = rfq3aa8.zYD7SXW6;
        if (postPaymentEventSharedViewModel2 != null) {
            postPaymentEventSharedViewModel2.updateBottomLogoVisibility$PaytmPps_release(false);
        }
        rfq3aa8.jdF33N();
    }

    public final void aNB31q() {
        ImageView imageView;
        ArrayList<String> bottomLogos;
        ArrayList<String> bottomLogos2;
        ArrayList<String> bottomLogos3;
        LinearLayout linearLayout;
        String poweredByLogoUrl;
        String poweredByLogoUrl2;
        Tk.GU39Hcg gU39Hcg;
        LinearLayout linearLayout2;
        Context context;
        Tk.GU39Hcg gU39Hcg2;
        LinearLayout linearLayout3;
        Context context2;
        Drawable drawableOsx7Pl0E;
        ImageView imageView2;
        ImageView imageView3;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.pz7TsV;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getPpsPaymnetInstrumentType() : null) == PaymentInstrumentTypes.UpiCircle && (gU39Hcg2 = this.gmzPK) != null && (linearLayout3 = gU39Hcg2.vo5p9AUA) != null && (context2 = linearLayout3.getContext()) != null && (drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(context2, Sk.LNd998w.ic_upi_circle_logo)) != null) {
            Tk.GU39Hcg gU39Hcg3 = this.gmzPK;
            if (gU39Hcg3 != null && (imageView3 = gU39Hcg3.gmzPK) != null) {
                imageView3.setImageDrawable(drawableOsx7Pl0E);
            }
            Tk.GU39Hcg gU39Hcg4 = this.gmzPK;
            if (gU39Hcg4 == null || (imageView2 = gU39Hcg4.gmzPK) == null) {
                return;
            }
            p236hl.MY3jR.eszJ2B0a.qLLw0g(imageView2);
            return;
        }
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.pz7TsV;
        if (postPaymentTransactionUIDataModel2 == null || (poweredByLogoUrl = postPaymentTransactionUIDataModel2.getPoweredByLogoUrl()) == null || !(!StringsKt.isBlank(poweredByLogoUrl))) {
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = this.pz7TsV;
            if (postPaymentTransactionUIDataModel3 == null || (bottomLogos3 = postPaymentTransactionUIDataModel3.getBottomLogos()) == null || !bottomLogos3.contains("UPI_AUTOPAY")) {
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel4 = this.pz7TsV;
                if (postPaymentTransactionUIDataModel4 == null || (bottomLogos2 = postPaymentTransactionUIDataModel4.getBottomLogos()) == null || !bottomLogos2.contains("UPI")) {
                    PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel5 = this.pz7TsV;
                    if (postPaymentTransactionUIDataModel5 == null || (bottomLogos = postPaymentTransactionUIDataModel5.getBottomLogos()) == null || !bottomLogos.contains("UPI_RUPAY")) {
                        Tk.GU39Hcg gU39Hcg5 = this.gmzPK;
                        if (gU39Hcg5 != null && (imageView = gU39Hcg5.gmzPK) != null) {
                            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(imageView);
                        }
                    } else {
                        sVizei(PostPaymentBottomLogoType.UPI_RUPAY);
                    }
                } else {
                    sVizei(PostPaymentBottomLogoType.UPI);
                }
            } else {
                sVizei(PostPaymentBottomLogoType.UPI_AUTOPAY);
            }
        } else {
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel6 = this.pz7TsV;
            if (postPaymentTransactionUIDataModel6 != null && (poweredByLogoUrl2 = postPaymentTransactionUIDataModel6.getPoweredByLogoUrl()) != null && (gU39Hcg = this.gmzPK) != null && (linearLayout2 = gU39Hcg.vo5p9AUA) != null && (context = linearLayout2.getContext()) != null) {
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                Tk.GU39Hcg gU39Hcg6 = this.gmzPK;
                o5z56vt6.vY04b(context, poweredByLogoUrl2, gU39Hcg6 != null ? gU39Hcg6.gmzPK : null);
            }
        }
        Tk.GU39Hcg gU39Hcg7 = this.gmzPK;
        if (gU39Hcg7 == null || (linearLayout = gU39Hcg7.vo5p9AUA) == null) {
            return;
        }
        linearLayout.setPadding(this.cOkM2, this.ca3iT, this.xnFvJEz, this.bBHqyf);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        SFBaseViewHolder sFBaseViewHolder = (SFBaseViewHolder) holder;
        Object item = getItem(sFBaseViewHolder.getAdapterPosition());
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
        sFBaseViewHolder.bind((View) item, null);
    }

    public final void bzHsCEa(PostPaymentEventSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.zYD7SXW6 = sharedViewModel;
    }

    public final Tk.Lx1jI ceTXybVl() {
        return this.sRtu3PUY;
    }

    public final VVpVRy d3penA() {
        return this.fdmP9GD;
    }

    public final int egsKh() {
        int itemCount = getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            Object item = getItem(i10);
            View view = item instanceof View ? (View) item : null;
            if (view != null) {
                Properties properties = view.getProperties();
                if (Intrinsics.areEqual(properties != null ? properties.getCustomType() : null, PostPaymentConstants.CASHBACK_CARD_TYPE)) {
                    return i10;
                }
            }
        }
        return -1;
    }

    public final SFMiYa f4bPf() {
        return this.lw3QOa;
    }

    public final void fIz14cTt() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.njNibPNp.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            View view = (View) next;
            ItX6BnZf itX6BnZf = ItX6BnZf.eszJ2B0a;
            String type = view.getType();
            Properties properties = view.getProperties();
            if (itX6BnZf.eLbhX59K(type, properties != null ? properties.getCustomType() : null)) {
                arrayList.add(view);
            }
        }
        if (arrayList.size() == this.njNibPNp.size()) {
            return;
        }
        this.njNibPNp.size();
        arrayList.size();
        this.njNibPNp.clear();
        this.njNibPNp.addAll(arrayList);
        SFRVHybridAdapter.updateAdapter$default(this, this.njNibPNp, null, 2, null);
        jNLC3lHE();
    }

    public final void gOqrBax(int i10) {
        this.i2VlO = i10;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public int getCustomViewItemType(String type, int i10) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1837028565:
                if (type.equals("custom-upi-card")) {
                    return 100153;
                }
                return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
            case -1806041501:
                return !type.equals(PostPaymentConstants.CASHBACK_CARD_TYPE) ? ViewHolderFactory.CUSTOM_WIDGET_TYPE : PostPaymentConstants.CASHBACK_CARD_VIEW_TYPE;
            case -1691852948:
                if (type.equals("custom-empty-card")) {
                    return 100154;
                }
                return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
            case -1688241961:
                if (type.equals("custom-primary-card")) {
                    return 100151;
                }
                return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
            case -1182030427:
                if (type.equals("custom-secondary-card")) {
                    return 100152;
                }
                return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
            case -526053719:
                return !type.equals(PostPaymentConstants.PRIMARY_CARD_REVAMP_TYPE) ? ViewHolderFactory.CUSTOM_WIDGET_TYPE : PostPaymentConstants.PRIMARY_CARD_VIEWTYPE_REVAMP;
            case -349128988:
                return !type.equals(PostPaymentConstants.PRIMARY_CARD_V2_TYPE) ? ViewHolderFactory.CUSTOM_WIDGET_TYPE : PostPaymentConstants.PRIMARY_CARD_VIEWTYPE_V2;
            case 2002583278:
                if (type.equals("custom-fail-primary-card")) {
                    return 100156;
                }
                return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
            case 2010881548:
                if (type.equals("bottom-logos-view")) {
                    return 100155;
                }
                return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
            case 2055805344:
                if (type.equals("mandate-primary-card")) {
                    return 100157;
                }
                return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
            default:
                return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i10) {
            case 100151:
                this.fdmP9GD = VVpVRy.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                VVpVRy vVpVRy = this.fdmP9GD;
                Intrinsics.checkNotNull(vVpVRy);
                return new HicDZW(this, vVpVRy);
            case 100152:
                this.dNE3s = NUIvmoc.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                NUIvmoc nUIvmoc = this.dNE3s;
                Intrinsics.checkNotNull(nUIvmoc);
                return new Lx1jI(this, nUIvmoc);
            case 100153:
            default:
                return new N1vNRFSd(this, new android.view.View(parent.getContext()));
            case 100154:
                return new N1vNRFSd(this, new android.view.View(parent.getContext()));
            case 100155:
                this.gmzPK = Tk.GU39Hcg.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                Tk.GU39Hcg gU39Hcg = this.gmzPK;
                Intrinsics.checkNotNull(gU39Hcg);
                return new AAnYcst(this, gU39Hcg);
            case 100156:
                this.vskcqLTQ = Tk.Bv3FS.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                Tk.Bv3FS bv3FS = this.vskcqLTQ;
                Intrinsics.checkNotNull(bv3FS);
                return new XbU7b(this, bv3FS);
            case 100157:
                this.sRtu3PUY = Tk.Lx1jI.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                Tk.Lx1jI lx1jI = this.sRtu3PUY;
                Intrinsics.checkNotNull(lx1jI);
                return new W7Cnq5(this, lx1jI);
            case PostPaymentConstants.PRIMARY_CARD_VIEWTYPE_V2 /* 100158 */:
                this.ytgMq = U080F.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                U080F u080f = this.ytgMq;
                Intrinsics.checkNotNull(u080f);
                return new JQAVH(this, u080f);
            case PostPaymentConstants.CASHBACK_CARD_VIEW_TYPE /* 100159 */:
                Tk.HicDZW hicDZWELbhX59K = Tk.HicDZW.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(hicDZWELbhX59K, "inflate(...)");
                this.qLTwSRg = hicDZWELbhX59K;
                return new C1498RFQ3AA8(this, hicDZWELbhX59K);
            case PostPaymentConstants.PRIMARY_CARD_VIEWTYPE_REVAMP /* 100160 */:
                SFMiYa sFMiYaELbhX59K = SFMiYa.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(sFMiYaELbhX59K, "inflate(...)");
                this.lw3QOa = sFMiYaELbhX59K;
                return new GU39Hcg(this, sFMiYaELbhX59K);
        }
    }

    public final void hOK23P5(int i10, int i11, int i12, int i13) {
        this.cOkM2 = i10;
        this.xnFvJEz = i11;
        this.ca3iT = i12;
        this.bBHqyf = i13;
    }

    public final void jNLC3lHE() {
        TransactionStatus txnStatus;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.pz7TsV;
        TransactionStatus txnStatus2 = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null;
        this.njNibPNp.size();
        Objects.toString(txnStatus2);
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.pz7TsV;
        if (postPaymentTransactionUIDataModel2 != null && (txnStatus = postPaymentTransactionUIDataModel2.getTxnStatus()) != null && txnStatus.equals(TransactionStatus.PROCESSING)) {
            Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
            if (!mY3jR.fIz14cTt() && !mY3jR.nZaGFW()) {
                RecyclerView recyclerView = this.vo5p9AUA;
                if (recyclerView != null) {
                    recyclerView.post(new Runnable() { // from class: kl.MY3jR
                        @Override // java.lang.Runnable
                        public final void run() {
                            RFQ3AA8.kOOHmYh(this.njNibPNp);
                        }
                    });
                    return;
                }
                return;
            }
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.zYD7SXW6;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.updateBottomLogoVisibility$PaytmPps_release(false);
        }
        jdF33N();
    }

    public final void jdF33N() {
        View view;
        Object next;
        View view2;
        Properties properties;
        this.njNibPNp.size();
        ArrayList arrayList = this.njNibPNp;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it2.next();
                    view2 = (View) next;
                }
            } while (!Intrinsics.areEqual((view2 == null || (properties = view2.getProperties()) == null) ? null : properties.getCustomType(), "bottom-logos-view"));
            view = (View) next;
        } else {
            view = null;
        }
        if (view == null) {
            this.njNibPNp.size();
            View view3 = new View("custom");
            SFJsonObject sFJsonObject = new SFJsonObject();
            sFJsonObject.put("custom_type", "bottom-logos-view");
            view3.setProperties(new Properties(sFJsonObject));
            HashMap<Object, Object> stateMap = view3.getStateMap();
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.pz7TsV;
            stateMap.put("TXNSTATUS", postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null);
            this.njNibPNp.add(view3);
        } else {
            this.njNibPNp.size();
            notifyModelChanged(this.njNibPNp.size() - 1);
        }
        SFRVHybridAdapter.updateAdapter$default(this, this.njNibPNp, null, 2, null);
    }

    public final void m7KrVcu(PostPaymentAnalyticsViewModel analyticsViewModel) {
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        this.xINpNt2d = analyticsViewModel;
    }

    public final Ln4GY myMyVU() {
        PrimaryCardRevampView primaryCardRevampView;
        SFMiYa sFMiYa = this.lw3QOa;
        if (sFMiYa != null && (primaryCardRevampView = sFMiYa.gmzPK) != null) {
            return primaryCardRevampView;
        }
        U080F u080f = this.ytgMq;
        if (u080f != null) {
            return u080f.gmzPK;
        }
        return null;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.vo5p9AUA = recyclerView;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, i10);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void onViewAttachedToWindow(RecyclerView.GMtmhHQ holder, Object obj) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof SFBaseViewHolder) || !(obj instanceof View)) {
            super.onViewAttachedToWindow(holder, obj);
        } else {
            SFBaseViewHolder sFBaseViewHolder = (SFBaseViewHolder) holder;
            sFBaseViewHolder.onViewAttachedToWindow(sFBaseViewHolder, (View) obj);
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void onViewDetachedFromWindow(RecyclerView.GMtmhHQ holder, Object obj) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder, obj);
        if (!(holder instanceof SFBaseViewHolder) || !(obj instanceof View)) {
            super.onViewDetachedFromWindow(holder, obj);
        } else {
            SFBaseViewHolder sFBaseViewHolder = (SFBaseViewHolder) holder;
            sFBaseViewHolder.onViewDetachedFromWindow(sFBaseViewHolder, (View) obj);
        }
    }

    public final void rrOpSI(int i10) {
        this.zigsCJW = i10;
    }

    public final void sVizei(PostPaymentBottomLogoType bottomLogoType) {
        LinearLayout linearLayout;
        Context context;
        Intrinsics.checkNotNullParameter(bottomLogoType, "bottomLogoType");
        Objects.toString(bottomLogoType);
        Tk.GU39Hcg gU39Hcg = this.gmzPK;
        if (gU39Hcg == null || (linearLayout = gU39Hcg.vo5p9AUA) == null || (context = linearLayout.getContext()) == null) {
            return;
        }
        CllibSdkUtils cllibSdkUtils = CllibSdkUtils.INSTANCE;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.pz7TsV;
        cllibSdkUtils.getCommonPoweredByLogo(context, postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getPspName() : null, O5Z56VT6.eszJ2B0a.o2Yc6s8(bottomLogoType), p205gl.O5Z56VT6.eszJ2B0a.z3luKc(), new Bv3FS());
    }

    public final U080F sgXstV() {
        return this.ytgMq;
    }

    public final void wZvYQ(ArrayList views) {
        Intrinsics.checkNotNullParameter(views, "views");
        this.njNibPNp.size();
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.zYD7SXW6;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.updateBottomLogoVisibility$PaytmPps_release(false);
        }
        this.njNibPNp.clear();
        this.njNibPNp.addAll(views);
        SFRVHybridAdapter.updateAdapter$default(this, this.njNibPNp, null, 2, null);
        jNLC3lHE();
    }

    public final void wtGiK9b(int i10) {
        Object next;
        Object next2;
        Properties properties;
        View view;
        Properties properties2;
        this.njNibPNp.size();
        Iterator it2 = this.njNibPNp.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                view = (View) next;
            }
        } while (!Intrinsics.areEqual((view == null || (properties2 = view.getProperties()) == null) ? null : properties2.getCustomType(), "custom-empty-card"));
        if (next == null) {
            View view2 = new View("custom");
            SFJsonObject sFJsonObject = new SFJsonObject();
            sFJsonObject.put("custom_type", "custom-empty-card");
            view2.setProperties(new Properties(sFJsonObject));
            view2.setMaxItemsShown(i10);
            HashMap<Object, Object> stateMap = view2.getStateMap();
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.pz7TsV;
            stateMap.put("TXNSTATUS", postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null);
            this.njNibPNp.add(view2);
            this.njNibPNp.size();
        } else {
            Iterator it3 = this.njNibPNp.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it3.next();
                    properties = ((View) next2).getProperties();
                }
            } while (!Intrinsics.areEqual(properties != null ? properties.getCustomType() : null, "custom-empty-card"));
            View view3 = (View) next2;
            if (view3 != null) {
                view3.setMaxItemsShown(i10);
            }
            this.njNibPNp.size();
        }
        SFRVHybridAdapter.updateAdapter$default(this, this.njNibPNp, null, 2, null);
    }

    public final NUIvmoc ydGaB1bU() {
        return this.dNE3s;
    }

    public final void yiLiUsMh(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        this.pz7TsV = postPaymentTransactionUIDataModel;
    }

    public final Tk.HicDZW z3luKc() {
        return this.qLTwSRg;
    }

    public final void gA0EO(List views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (views.isEmpty()) {
            Objects.toString(views);
        } else {
            ((View) views.listIterator().next()).getTitle();
            views.toString();
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.zYD7SXW6;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.updateBottomLogoVisibility$PaytmPps_release(false);
        }
        final ArrayList arrayList = new ArrayList();
        try {
            this.njNibPNp.size();
            views.size();
            Objects.toString(views.listIterator());
            Iterator it2 = this.njNibPNp.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            View view = null;
            View view2 = null;
            View view3 = null;
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                View view4 = (View) next;
                if (Intrinsics.areEqual(view4.getProperties().getCustomType(), lLImZ.iYu) || Intrinsics.areEqual(view4.getProperties().getCustomType(), "custom-primary-card") || Intrinsics.areEqual(view4.getProperties().getCustomType(), "mandate-primary-card") || Intrinsics.areEqual(view4.getProperties().getCustomType(), PostPaymentConstants.PRIMARY_CARD_V2_TYPE) || Intrinsics.areEqual(view4.getProperties().getCustomType(), PostPaymentConstants.PRIMARY_CARD_REVAMP_TYPE)) {
                    view = view4;
                } else if (Intrinsics.areEqual(view4.getProperties().getCustomType(), PostPaymentConstants.CASHBACK_CARD_TYPE)) {
                    view2 = view4;
                } else if (Intrinsics.areEqual(view4.getProperties().getCustomType(), "custom-secondary-card")) {
                    view3 = view4;
                }
            }
            if (view != null) {
                arrayList.add(view);
            }
            if (view2 != null) {
                arrayList.add(view2);
            }
            if (view3 != null) {
                arrayList.add(view3);
            }
            arrayList.addAll(views);
        } catch (Exception e10) {
            e10.getMessage();
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        updateAdapter(arrayList2, new Runnable() { // from class: kl.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.fk0tr(this.njNibPNp, arrayList);
            }
        });
        jNLC3lHE();
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i10, payloads);
    }
}
