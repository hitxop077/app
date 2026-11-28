package M8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.ppsEnum.BanKPPSBottomLogoType;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.view.widget.BankMTPpsSecondaryCardView;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import com.paytmbank.ppssdk.widget.BankPPSMinimalisticPrimaryCardView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class NkLCk extends SFRVHybridAdapter {
    public int bBHqyf;
    public Db8eU7XV cOkM2;
    public int ca3iT;
    public int dNE3s;
    public PI2oT3rO fdmP9GD;
    public FL9zl3 gmzPK;
    public int i2VlO;
    public final ArrayList njNibPNp;
    public MkXy0K3 pz7TsV;
    public RecyclerView vo5p9AUA;
    public BankPPSPostTransactionUIDataModel vskcqLTQ;
    public R0 xINpNt2d;
    public int xnFvJEz;
    public BankPPSPostTxnEventSharedViewModelBankPPS zYD7SXW6;
    public int zigsCJW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NkLCk(ArrayList listOfViews) {
        super(new TEyEX());
        Intrinsics.checkNotNullParameter(listOfViews, "listOfViews");
        this.njNibPNp = listOfViews;
        this.zigsCJW = 8;
        this.ca3iT = 100;
        this.bBHqyf = 16;
        this.xnFvJEz = 16;
        listOfViews.size();
        int size = listOfViews.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = listOfViews.get(i10);
            i10++;
            ((View) obj).getViewItemsType();
        }
        Objects.toString(Unit.INSTANCE);
    }

    public static final void c1pvtY(NkLCk nkLCk) {
        RecyclerView recyclerView = nkLCk.vo5p9AUA;
        int measuredHeight = nkLCk.dNE3s - ((recyclerView != null ? recyclerView.getMeasuredHeight() : 0) + nkLCk.i2VlO);
        nkLCk.njNibPNp.size();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = nkLCk.vskcqLTQ;
        Objects.toString(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() : null);
        if (measuredHeight >= 1) {
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = nkLCk.vskcqLTQ;
            if ((bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getBankPPSTxnStatus() : null) == BankPPSTxnStatus.PROCESSING) {
                nkLCk.njNibPNp.size();
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = nkLCk.vskcqLTQ;
                Objects.toString(bankPPSPostTransactionUIDataModel3 != null ? bankPPSPostTransactionUIDataModel3.getBankPPSTxnStatus() : null);
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = nkLCk.zYD7SXW6;
                if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
                    bankPPSPostTxnEventSharedViewModelBankPPS.updateBottomLogoVisibility(true);
                    return;
                }
                return;
            }
        }
        nkLCk.njNibPNp.size();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = nkLCk.vskcqLTQ;
        Objects.toString(bankPPSPostTransactionUIDataModel4 != null ? bankPPSPostTransactionUIDataModel4.getBankPPSTxnStatus() : null);
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = nkLCk.zYD7SXW6;
        if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS2.updateBottomLogoVisibility(false);
        }
        nkLCk.sMxPLer();
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public final void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        android.view.View view = holder.itemView;
        if (view != null) {
            view.getId();
        }
        android.view.View view2 = holder.itemView;
        if (view2 != null) {
            view2.toString();
        }
        SFBaseViewHolder sFBaseViewHolder = (SFBaseViewHolder) holder;
        Object item = getItem(sFBaseViewHolder.getAdapterPosition());
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.one97.storefront.modal.sfcommon.View");
        sFBaseViewHolder.bind((View) item, null);
    }

    public final void eImdmIyv(BanKPPSBottomLogoType banKPPSBottomLogoType) {
        LinearLayout linearLayout;
        Context context;
        Intrinsics.checkNotNullParameter(banKPPSBottomLogoType, "banKPPSBottomLogoType");
        FL9zl3 fL9zl3 = this.gmzPK;
        if (fL9zl3 == null || (linearLayout = fL9zl3.vo5p9AUA) == null || (context = linearLayout.getContext()) == null) {
            return;
        }
        AfGFIA.aXYSYCVY(context, BankMTPpsUtils.INSTANCE.getLogoUrlFromBottomLogoType(banKPPSBottomLogoType), new NrgHOGN(this));
    }

    public final void eTQUrp(List views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (views.isEmpty()) {
            views.toString();
        } else {
            ((View) views.listIterator().next()).getTitle();
            views.toString();
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.vskcqLTQ;
        if (bankPPSPostTransactionUIDataModel == null || !bankPPSPostTransactionUIDataModel.isFdProcessing()) {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.zYD7SXW6;
            if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
                bankPPSPostTxnEventSharedViewModelBankPPS.updateBottomLogoVisibility(false);
            }
            ArrayList arrayList = new ArrayList();
            try {
                this.njNibPNp.size();
                views.size();
                Objects.toString(views.listIterator());
                Iterator it2 = this.njNibPNp.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                View view = null;
                View view2 = null;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    View view3 = (View) next;
                    if (Intrinsics.areEqual(view3.getProperties().getCustomType(), "custom-fail-primary-card") || Intrinsics.areEqual(view3.getProperties().getCustomType(), "custom-primary-card") || Intrinsics.areEqual(view3.getProperties().getCustomType(), "mandate-primary-card")) {
                        view = view3;
                    } else if (Intrinsics.areEqual(view3.getProperties().getCustomType(), "custom-secondary-card")) {
                        view2 = view3;
                    }
                }
                if (view != null) {
                    arrayList.add(view);
                }
                if (view2 != null) {
                    arrayList.add(view2);
                }
                arrayList.addAll(views);
            } catch (Exception unused) {
            }
            this.njNibPNp.clear();
            this.njNibPNp.addAll(arrayList);
            SFRVHybridAdapter.updateAdapter$default(this, this.njNibPNp, null, 2, null);
            wtGiK9b();
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public final int getCustomViewItemType(String type, int i10) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type) {
            case "custom-upi-card":
                return 100153;
            case "custom-empty-card":
                return 100154;
            case "custom-primary-card":
                return 100151;
            case "custom-secondary-card":
                return 100152;
            case "custom-fail-primary-card":
                return 100156;
            case "bottom-logos-view":
                return 100155;
            case "mandate-primary-card":
                return 100157;
            default:
                return ViewHolderFactory.CUSTOM_WIDGET_TYPE;
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public final RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i10) {
            case 100151:
                android.view.View viewInflate = LayoutInflater.from(parent.getContext()).inflate(SvaBAkIt.bank_pps_primary_card_layout, parent, false);
                int i11 = KeEzd6Yp.primaryCv;
                BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = (BankPPSMTPpsPrimaryCardView) qxqs40.AAnYcst.eszJ2B0a(viewInflate, i11);
                if (bankPPSMTPpsPrimaryCardView == null) {
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
                }
                PI2oT3rO pI2oT3rO = new PI2oT3rO((FrameLayout) viewInflate, bankPPSMTPpsPrimaryCardView);
                Intrinsics.checkNotNullExpressionValue(pI2oT3rO, "inflate(...)");
                this.fdmP9GD = pI2oT3rO;
                return new PEHS84h(this, pI2oT3rO);
            case 100152:
                android.view.View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(SvaBAkIt.bank_pps_secondary_card_layout, parent, false);
                int i12 = KeEzd6Yp.secondaryCv;
                BankMTPpsSecondaryCardView bankMTPpsSecondaryCardView = (BankMTPpsSecondaryCardView) qxqs40.AAnYcst.eszJ2B0a(viewInflate2, i12);
                if (bankMTPpsSecondaryCardView == null) {
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i12)));
                }
                MkXy0K3 mkXy0K3 = new MkXy0K3((FrameLayout) viewInflate2, bankMTPpsSecondaryCardView);
                Intrinsics.checkNotNullExpressionValue(mkXy0K3, "inflate(...)");
                this.pz7TsV = mkXy0K3;
                return new QKCGraM(this, mkXy0K3);
            case 100153:
            default:
                return new Uax1Qkb(new android.view.View(parent.getContext()));
            case 100154:
                return new Uax1Qkb(new android.view.View(parent.getContext()));
            case 100155:
                FL9zl3 fL9zl3EszJ2B0a = FL9zl3.eszJ2B0a(LayoutInflater.from(parent.getContext()).inflate(SvaBAkIt.bank_pps_bottom_logos_layout, parent, false));
                Intrinsics.checkNotNullExpressionValue(fL9zl3EszJ2B0a, "inflate(...)");
                this.gmzPK = fL9zl3EszJ2B0a;
                return new QwG7ExJ(this, fL9zl3EszJ2B0a);
            case 100156:
                android.view.View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(SvaBAkIt.bank_pps_layout_minimalistic_primary_card, parent, false);
                int i13 = KeEzd6Yp.minimilisticCv;
                BankPPSMinimalisticPrimaryCardView bankPPSMinimalisticPrimaryCardView = (BankPPSMinimalisticPrimaryCardView) qxqs40.AAnYcst.eszJ2B0a(viewInflate3, i13);
                if (bankPPSMinimalisticPrimaryCardView == null) {
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i13)));
                }
                Qq2TyU2J qq2TyU2J = new Qq2TyU2J((FrameLayout) viewInflate3, bankPPSMinimalisticPrimaryCardView);
                Intrinsics.checkNotNullExpressionValue(qq2TyU2J, "inflate(...)");
                return new TYys0Y(this, qq2TyU2J);
            case 100157:
                Db8eU7XV db8eU7XV = this.cOkM2;
                if (db8eU7XV == null) {
                    android.view.View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(SvaBAkIt.bank_pps_mandate_primary_card_layout, parent, false);
                    int i14 = KeEzd6Yp.mandatePrimaryCv;
                    BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView = (BankPPSMTPpsMandatePrimaryCardView) qxqs40.AAnYcst.eszJ2B0a(viewInflate4, i14);
                    if (bankPPSMTPpsMandatePrimaryCardView == null) {
                        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate4.getResources().getResourceName(i14)));
                    }
                    db8eU7XV = new Db8eU7XV((FrameLayout) viewInflate4, bankPPSMTPpsMandatePrimaryCardView);
                    this.cOkM2 = db8eU7XV;
                    Intrinsics.checkNotNullExpressionValue(db8eU7XV, "also(...)");
                }
                return new EcP69(this, db8eU7XV);
        }
    }

    public final void mK94T(ArrayList views) {
        Intrinsics.checkNotNullParameter(views, "views");
        this.njNibPNp.size();
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.zYD7SXW6;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.updateBottomLogoVisibility(false);
        }
        this.njNibPNp.clear();
        this.njNibPNp.addAll(views);
        SFRVHybridAdapter.updateAdapter$default(this, this.njNibPNp, null, 2, null);
        wtGiK9b();
    }

    public final void nyeBEo() {
        ImageView imageView;
        ImageView imageView2;
        ArrayList<String> bottomLogos;
        ImageView imageView3;
        ArrayList<String> bottomLogos2;
        ImageView imageView4;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.vskcqLTQ;
        if (bankPPSPostTransactionUIDataModel == null || (bottomLogos2 = bankPPSPostTransactionUIDataModel.getBottomLogos()) == null || !bottomLogos2.contains("PCI")) {
            FL9zl3 fL9zl3 = this.gmzPK;
            if (fL9zl3 != null && (imageView = fL9zl3.zYD7SXW6) != null) {
                BankPpsExtensions.INSTANCE.gone(imageView);
            }
        } else {
            FL9zl3 fL9zl4 = this.gmzPK;
            if (fL9zl4 != null && (imageView4 = fL9zl4.zYD7SXW6) != null) {
                BankPpsExtensions.INSTANCE.gone(imageView4);
            }
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.vskcqLTQ;
        if (bankPPSPostTransactionUIDataModel2 == null || (bottomLogos = bankPPSPostTransactionUIDataModel2.getBottomLogos()) == null || !bottomLogos.contains("ISO")) {
            FL9zl3 fL9zl5 = this.gmzPK;
            if (fL9zl5 == null || (imageView2 = fL9zl5.gmzPK) == null) {
                return;
            }
            BankPpsExtensions.INSTANCE.gone(imageView2);
            return;
        }
        FL9zl3 fL9zl6 = this.gmzPK;
        if (fL9zl6 == null || (imageView3 = fL9zl6.gmzPK) == null) {
            return;
        }
        BankPpsExtensions.INSTANCE.show(imageView3);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.vo5p9AUA = recyclerView;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Objects.toString(holder);
        super.onBindViewHolder(holder, i10);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public final void onViewAttachedToWindow(RecyclerView.GMtmhHQ holder, Object obj) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof SFBaseViewHolder) || !(obj instanceof View)) {
            super.onViewAttachedToWindow(holder, obj);
        } else {
            SFBaseViewHolder sFBaseViewHolder = (SFBaseViewHolder) holder;
            sFBaseViewHolder.onViewAttachedToWindow(sFBaseViewHolder, (View) obj);
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public final void onViewDetachedFromWindow(RecyclerView.GMtmhHQ holder, Object obj) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder, obj);
        if (!(holder instanceof SFBaseViewHolder) || !(obj instanceof View)) {
            super.onViewDetachedFromWindow(holder, obj);
        } else {
            SFBaseViewHolder sFBaseViewHolder = (SFBaseViewHolder) holder;
            sFBaseViewHolder.onViewDetachedFromWindow(sFBaseViewHolder, (View) obj);
        }
    }

    public final void sMxPLer() {
        View view;
        BankPPSTxnMeta bankPPSTxnMeta;
        Object obj;
        View view2;
        Properties properties;
        this.njNibPNp.size();
        ArrayList arrayList = this.njNibPNp;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            do {
                if (i10 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i10);
                    i10++;
                    view2 = (View) obj;
                }
            } while (!Intrinsics.areEqual((view2 == null || (properties = view2.getProperties()) == null) ? null : properties.getCustomType(), "bottom-logos-view"));
            view = (View) obj;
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
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.vskcqLTQ;
            stateMap.put("TXNSTATUS", bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() : null);
            HashMap<Object, Object> stateMap2 = view3.getStateMap();
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.vskcqLTQ;
            stateMap2.put(BankMTPpsConstants.BANK_PPS_KEY_ISFD_PROCESSING, bankPPSPostTransactionUIDataModel2 != null ? Boolean.valueOf(bankPPSPostTransactionUIDataModel2.isFdProcessing()) : null);
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.vskcqLTQ;
            if (bankPPSPostTransactionUIDataModel3 != null && bankPPSPostTransactionUIDataModel3.isFdProcessing()) {
                HashMap<Object, Object> stateMap3 = view3.getStateMap();
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = this.vskcqLTQ;
                stateMap3.put("TIMELINES_INFO", (bankPPSPostTransactionUIDataModel4 == null || (bankPPSTxnMeta = bankPPSPostTransactionUIDataModel4.getBankPPSTxnMeta()) == null) ? null : bankPPSTxnMeta.getTimeLine());
            }
            this.njNibPNp.add(view3);
        } else {
            this.njNibPNp.size();
            notifyModelChanged(this.njNibPNp.size() - 1);
        }
        SFRVHybridAdapter.updateAdapter$default(this, this.njNibPNp, null, 2, null);
    }

    public final void wtGiK9b() {
        BankPPSTxnStatus bankPPSTxnStatus;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.vskcqLTQ;
        BankPPSTxnStatus bankPPSTxnStatus2 = bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() : null;
        this.njNibPNp.size();
        Objects.toString(bankPPSTxnStatus2);
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.vskcqLTQ;
        if (bankPPSPostTransactionUIDataModel2 != null && (bankPPSTxnStatus = bankPPSPostTransactionUIDataModel2.getBankPPSTxnStatus()) != null && bankPPSTxnStatus.equals(BankPPSTxnStatus.PROCESSING)) {
            BankPPSMtPPSGTMHelper bankPPSMtPPSGTMHelper = BankPPSMtPPSGTMHelper.INSTANCE;
            if (!bankPPSMtPPSGTMHelper.getPostTxnProcessingLogosPositionBelowPaymentCard() && !bankPPSMtPPSGTMHelper.isProcessingBottomThemeEnabled()) {
                RecyclerView recyclerView = this.vo5p9AUA;
                if (recyclerView != null) {
                    recyclerView.post(new Runnable() { // from class: M8.JYfojWs
                        @Override // java.lang.Runnable
                        public final void run() {
                            NkLCk.c1pvtY(this.njNibPNp);
                        }
                    });
                    return;
                }
                return;
            }
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.zYD7SXW6;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.updateBottomLogoVisibility(false);
        }
        sMxPLer();
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Objects.toString(holder);
        super.onBindViewHolder(holder, i10, payloads);
    }
}
