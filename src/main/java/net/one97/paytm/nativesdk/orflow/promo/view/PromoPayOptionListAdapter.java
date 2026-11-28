package net.one97.paytm.nativesdk.orflow.promo.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.orflow.promo.interfaces.BankOfferPPBLCheckBalanceListner;
import net.one97.paytm.nativesdk.orflow.promo.interfaces.UpiBankBalanceUpdateListener;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoPayOptionAdapterParam;
import net.one97.paytm.nativesdk.orflow.promo.view.viewholders.BaseViewHolder;
import net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewCCViewHolder;
import net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewCardViewHolder;
import net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoNewVpaViewHolder;
import net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoSavedInstrumentViewHolder;
import net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoUpiCCOnboardingViewHolder;
import net.one97.paytm.nativesdk.orflow.promo.view.viewholders.PromoUpiOnboardingViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010#\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u001c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010(R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u001a\u0010-\u001a\u00020\u00128\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0017¨\u00060"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/view/PromoPayOptionListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/content/Context;", "mContext", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/PromoPayOptionAdapterParam;", "mPayOptionItemList", "Landroid/view/View$OnClickListener;", "onClickListener", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiBankBalanceUpdateListener;", "upiBankBalanceUpdateListener", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/BankOfferPPBLCheckBalanceListner;", "checkBalanceListner", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;Landroid/view/View$OnClickListener;Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiBankBalanceUpdateListener;Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/BankOfferPPBLCheckBalanceListner;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "", "pinSet", "", p524r4.HicDZW.KEY_ACC_REF_ID, "updateUpiPinState", "(ZLjava/lang/String;)V", "newData", "updateData", "(Ljava/util/ArrayList;)V", "Landroid/content/Context;", "Ljava/util/ArrayList;", "Landroid/view/View$OnClickListener;", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/UpiBankBalanceUpdateListener;", "Lnet/one97/paytm/nativesdk/orflow/promo/interfaces/BankOfferPPBLCheckBalanceListner;", "viewTypeCC", "I", "getViewTypeCC", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoPayOptionListAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private final BankOfferPPBLCheckBalanceListner checkBalanceListner;
    private final Context mContext;
    private final ArrayList<PromoPayOptionAdapterParam> mPayOptionItemList;
    private final View.OnClickListener onClickListener;
    private final UpiBankBalanceUpdateListener upiBankBalanceUpdateListener;
    private final int viewTypeCC;

    public PromoPayOptionListAdapter(Context mContext, ArrayList<PromoPayOptionAdapterParam> mPayOptionItemList, View.OnClickListener onClickListener, UpiBankBalanceUpdateListener upiBankBalanceUpdateListener, BankOfferPPBLCheckBalanceListner checkBalanceListner) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPayOptionItemList, "mPayOptionItemList");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        Intrinsics.checkNotNullParameter(upiBankBalanceUpdateListener, "upiBankBalanceUpdateListener");
        Intrinsics.checkNotNullParameter(checkBalanceListner, "checkBalanceListner");
        this.mContext = mContext;
        this.mPayOptionItemList = mPayOptionItemList;
        this.onClickListener = onClickListener;
        this.upiBankBalanceUpdateListener = upiBankBalanceUpdateListener;
        this.checkBalanceListner = checkBalanceListner;
        this.viewTypeCC = 1000;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.mPayOptionItemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        return this.mPayOptionItemList.get(position).getVIEWTYPE();
    }

    public final int getViewTypeCC() {
        return this.viewTypeCC;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (position == -1 || position >= this.mPayOptionItemList.size()) {
            return;
        }
        ((BaseViewHolder) holder).bindView(this.mPayOptionItemList.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        BaseViewHolder baseViewHolderCreate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 2) {
            baseViewHolderCreate = PromoNewCardViewHolder.INSTANCE.create(this.mContext, parent);
        } else if (viewType == this.viewTypeCC) {
            baseViewHolderCreate = PromoNewCCViewHolder.INSTANCE.create(this.mContext, parent);
        } else if (viewType == 1) {
            baseViewHolderCreate = PromoSavedInstrumentViewHolder.INSTANCE.create(this.mContext, parent, null, null);
        } else if (viewType == 4) {
            baseViewHolderCreate = PromoNewVpaViewHolder.INSTANCE.create(this.mContext, parent);
        } else if (viewType == 12) {
            baseViewHolderCreate = PromoSavedInstrumentViewHolder.INSTANCE.create(this.mContext, parent, this.upiBankBalanceUpdateListener, this.checkBalanceListner);
        } else if (viewType == 3) {
            baseViewHolderCreate = PromoSavedInstrumentViewHolder.INSTANCE.create(this.mContext, parent, this.upiBankBalanceUpdateListener, null);
        } else if (viewType == 6 || viewType == 5) {
            baseViewHolderCreate = PromoSavedInstrumentViewHolder.INSTANCE.create(this.mContext, parent, null, this.checkBalanceListner);
        } else if (viewType == 13) {
            baseViewHolderCreate = PromoUpiCCOnboardingViewHolder.INSTANCE.create(this.mContext, parent);
        } else {
            baseViewHolderCreate = viewType == 14 ? PromoUpiOnboardingViewHolder.INSTANCE.create(this.mContext, parent) : PromoSavedInstrumentViewHolder.INSTANCE.create(this.mContext, parent, null, null);
        }
        if (baseViewHolderCreate != null) {
            baseViewHolderCreate.setOnClickListener(this.onClickListener);
        }
        return baseViewHolderCreate;
    }

    public final void updateData(ArrayList<PromoPayOptionAdapterParam> newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        this.mPayOptionItemList.clear();
        this.mPayOptionItemList.addAll(newData);
        notifyDataSetChanged();
    }

    public final void updateUpiPinState(boolean pinSet, String accRefId) {
        if (!pinSet) {
            notifyDataSetChanged();
            return;
        }
        if (accRefId == null || accRefId.length() == 0) {
            notifyDataSetChanged();
            return;
        }
        ArrayList<PromoPayOptionAdapterParam> arrayList = this.mPayOptionItemList;
        ArrayList<PromoPayOptionAdapterParam> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            PromoPayOptionAdapterParam promoPayOptionAdapterParam = (PromoPayOptionAdapterParam) obj;
            if (promoPayOptionAdapterParam.getVIEWTYPE() == 3 && (promoPayOptionAdapterParam.getData() instanceof VpaBankAccountDetail)) {
                BaseDataModel data = promoPayOptionAdapterParam.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail");
                if (Intrinsics.areEqual(((VpaBankAccountDetail) data).getAccRefId(), accRefId)) {
                    arrayList2.add(obj);
                }
            }
        }
        PromoPayOptionAdapterParam promoPayOptionAdapterParam2 = null;
        for (PromoPayOptionAdapterParam promoPayOptionAdapterParam3 : arrayList2) {
            if (promoPayOptionAdapterParam3.getData() instanceof VpaBankAccountDetail) {
                BaseDataModel data2 = promoPayOptionAdapterParam3.getData();
                Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail");
                ((VpaBankAccountDetail) data2).setMpinSet("Y");
                promoPayOptionAdapterParam2 = promoPayOptionAdapterParam3;
            }
        }
        if (promoPayOptionAdapterParam2 != null) {
            notifyItemChanged(this.mPayOptionItemList.indexOf(promoPayOptionAdapterParam2));
        }
    }
}
