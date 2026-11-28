package net.one97.paytm.landingpage.adapter;

import Ac.RFQ3AA8;
import android.app.Activity;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.paytm.utils.LksRT6;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.ga.GaBuilder;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.Promotion;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAPromotionImpression;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRHomeFragmentWidgetAdapterTravel extends RecyclerView.GU39Hcg {
    public WeakReference gmzPK;
    public List njNibPNp;
    public MY3jR pz7TsV;
    public FragmentManager vo5p9AUA;
    public Activity vskcqLTQ;
    public boolean xINpNt2d;
    public String zYD7SXW6;
    public int fdmP9GD = 0;
    public IGAHandlerListener bBHqyf = new AnonymousClass1();
    public Map i2VlO = new HashMap();
    public Map dNE3s = new HashMap();
    public Map zigsCJW = new HashMap();
    public Map ca3iT = new HashMap();

    /* JADX INFO: renamed from: net.one97.paytm.landingpage.adapter.CJRHomeFragmentWidgetAdapterTravel$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnonymousClass1 implements IGAHandlerListener {
        public AnonymousClass1() {
        }

        @Override // net.one97.storefront.listeners.IGAHandlerListener
        public void fireImpression(final Item item, final int i10) {
            if (CJRHomeFragmentWidgetAdapterTravel.this.zigsCJW == null) {
                return;
            }
            String str = item.getmId();
            final int iIntValue = CJRHomeFragmentWidgetAdapterTravel.this.zigsCJW.containsKey(str) ? ((Integer) CJRHomeFragmentWidgetAdapterTravel.this.zigsCJW.get(str)).intValue() : -1;
            item.getType();
            item.getParentType();
            item.getmId();
            if (iIntValue != -1) {
                boolean zBooleanValue = CJRHomeFragmentWidgetAdapterTravel.this.dNE3s.containsKey(Integer.valueOf(iIntValue)) ? ((Boolean) CJRHomeFragmentWidgetAdapterTravel.this.dNE3s.get(Integer.valueOf(iIntValue))).booleanValue() : false;
                if (!CJRHomeFragmentWidgetAdapterTravel.this.xINpNt2d) {
                    zBooleanValue = true;
                }
                if (!zBooleanValue || item.isGaAdded()) {
                    CJRHomeFragmentWidgetAdapterTravel.this.ca3iT.put(str, item);
                } else {
                    item.setGaAdded(true);
                    com.paytm.utility.storage.MY3jR.eszJ2B0a(new Function0() { // from class: net.one97.paytm.landingpage.adapter.MY3jR
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return this.njNibPNp.aXYSYCVY(iIntValue, item, i10);
                        }
                    });
                }
            }
        }

        @Override // net.one97.storefront.listeners.IGAClickListener
        public boolean isClickEnable() {
            return true;
        }

        @Override // net.one97.storefront.listeners.IGAClickListener
        public void onItemClick(Item item, int i10) {
            CJRHomeFragmentWidgetAdapterTravel.this.oyaOvpOs(item, i10, false);
        }

        public final /* synthetic */ Unit aXYSYCVY(int i10, Item item, int i11) {
            new HashMap();
            View view = (View) CJRHomeFragmentWidgetAdapterTravel.this.njNibPNp.get(i10);
            if (view != null && view.getGaData() != null) {
                String str = (String) view.getGaData().get(RFQ3AA8.GTM_KEY_GA_KEY);
                Promotion promotionBuildPromotion = GaBuilder.buildPromotion(item, i11, i10);
                ArrayList arrayList = new ArrayList();
                arrayList.add(promotionBuildPromotion);
                promotionBuildPromotion.setName(str);
                GAPromotionImpression gAPromotionImpression = new GAPromotionImpression();
                GAPromotionImpression.PromoView promoView = new GAPromotionImpression.PromoView();
                promoView.setImpressionsList(arrayList);
                gAPromotionImpression.setPromotion(promoView);
                HashMap<String, Object> map = new HashMap<>();
                map.put(GAUtil.EVENT, "promotionImpression");
                map.put("screenName", "/");
                map.put(GAUtil.CUSTOMER_ID, SFArtifact.getInstance().getCommunicationListener().getUserId(SFArtifact.getInstance().getContext()));
                map.put("vertical_name", LksRT6.eszJ2B0a(CJRHomeFragmentWidgetAdapterTravel.this.zYD7SXW6));
                map.put(HKdYpEQOaC.NLbeHZwkddx, new Gson().fromJson(gAPromotionImpression.toJson(), new TypeToken<HashMap<String, Object>>() { // from class: net.one97.paytm.landingpage.adapter.CJRHomeFragmentWidgetAdapterTravel.1.1
                }.getType()));
                SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap(RMYshdd.cNmgERCtQpdOSIG, map, SFArtifact.getInstance().getContext());
            }
            return null;
        }

        @Override // net.one97.storefront.listeners.IGAClickListener
        public void onItemClick(Item item, int i10, boolean z10) {
            CJRHomeFragmentWidgetAdapterTravel.this.oyaOvpOs(item, i10, z10);
        }

        @Override // net.one97.storefront.listeners.IGAHandlerListener
        public void fireImpression(View view, int i10) {
            Iterator<Item> it2 = view.getItems().iterator();
            while (it2.hasNext()) {
                String str = it2.next().getmId();
                if (!TextUtils.isEmpty(str) && CJRHomeFragmentWidgetAdapterTravel.this.ca3iT.containsKey(str)) {
                    Item item = (Item) CJRHomeFragmentWidgetAdapterTravel.this.ca3iT.get(str);
                    if (item != null) {
                        int i11 = 0;
                        for (int i12 = 0; i12 < view.getItems().size(); i12++) {
                            if (view.getItems().get(i12).getmId().equalsIgnoreCase(str)) {
                                i11 = i12;
                                break;
                            }
                        }
                        fireImpression(item, i11);
                        CJRHomeFragmentWidgetAdapterTravel.this.ca3iT.remove(str);
                    }
                } else if (i10 == 0 && view.getItems() != null && view.getItems().size() > 0) {
                    Item item2 = view.getItems().get(i10);
                    if (item2.getAddedtoGA() != null && !item2.getAddedtoGA().booleanValue()) {
                        fireImpression(item2, i10);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void nimiGA(CJRHomePageItem cJRHomePageItem, int i10, String str, String str2);
    }

    public CJRHomeFragmentWidgetAdapterTravel(Activity activity, List list, FragmentManager fragmentManager, WeakReference weakReference, MY3jR mY3jR, String str) {
        this.njNibPNp = list;
        this.vo5p9AUA = fragmentManager;
        this.gmzPK = weakReference;
        this.vskcqLTQ = activity;
        bsO5Vo();
        this.pz7TsV = mY3jR;
        this.zYD7SXW6 = str;
    }

    public final void bsO5Vo() {
        if (this.njNibPNp != null) {
            for (int i10 = 0; i10 < this.njNibPNp.size(); i10++) {
                Iterator<Item> it2 = ((View) this.njNibPNp.get(i10)).mItems.iterator();
                while (it2.hasNext()) {
                    String str = it2.next().getmId();
                    if (!this.zigsCJW.containsKey(str)) {
                        this.zigsCJW.put(str, Integer.valueOf(i10));
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List list = this.njNibPNp;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return WidgetLayoutType.INSTANCE.getLayoutTypeIndexfromName((View) this.njNibPNp.get(i10));
    }

    public void jAM6dcNA() {
        this.xINpNt2d = true;
    }

    public void n84TFkA9(List list) {
        int size = this.njNibPNp.size();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                View view = (View) it2.next();
                List list2 = this.njNibPNp;
                if (list2 != null) {
                    Iterator it3 = list2.iterator();
                    do {
                        if (!it3.hasNext()) {
                            this.njNibPNp.add(view);
                            break;
                        }
                    } while (view.getId().longValue() != ((View) it3.next()).getId().longValue());
                }
            }
        }
        bsO5Vo();
        notifyItemRangeInserted(size, this.njNibPNp.size() - size);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
        View view = (View) this.njNibPNp.get(i10);
        HashMap map = new HashMap();
        map.put(RFQ3AA8.GTM_KEY_GA_KEY, "/-" + view.getGaKey() + RFQ3AA8.GTM_CONSTANTS_SEPERATER + view.getTitle() + "_" + view.getType());
        view.setGaData(map);
        ((SFBaseViewHolder) gMtmhHQ).bind(view, null);
        if (this.dNE3s.containsKey(Integer.valueOf(i10))) {
            return;
        }
        this.i2VlO.put(gMtmhHQ, (View) this.njNibPNp.get(i10));
        this.dNE3s.put(Integer.valueOf(i10), Boolean.FALSE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return ViewHolderFactory.getViewHolder(viewGroup, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(i10)), this.vo5p9AUA, this.bBHqyf, null);
    }

    public void oyaOvpOs(Item item, int i10, boolean z10) {
        String title;
        CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) new Gson().fromJson(new Gson().toJson(item), CJRHomePageItem.class);
        cJRHomePageItem.setLayoutType(item.getParentType());
        if (this.pz7TsV != null) {
            String containerinstatnceid = item.getContainerinstatnceid();
            new HashMap();
            int iIntValue = this.zigsCJW.containsKey(item.getmId()) ? ((Integer) this.zigsCJW.get(item.getmId())).intValue() : -1;
            if (iIntValue != -1) {
                View view = (View) this.njNibPNp.get(iIntValue);
                if (view == null || view.getGaData() == null) {
                    return;
                } else {
                    title = view.getTitle();
                }
            } else {
                title = "";
            }
            this.pz7TsV.nimiGA(cJRHomePageItem, i10, containerinstatnceid, title);
        }
    }

    public void rJCQt16() {
        Map map;
        if (this.xINpNt2d && (map = this.i2VlO) != null && map.size() > 0) {
            Iterator it2 = this.i2VlO.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                RecyclerView.GMtmhHQ gMtmhHQ = (RecyclerView.GMtmhHQ) entry.getKey();
                View view = (View) entry.getValue();
                Rect rect = new Rect();
                WeakReference weakReference = this.gmzPK;
                if (weakReference != null && weakReference.get() != null && (this.gmzPK.get() instanceof android.view.View)) {
                    ((android.view.View) this.gmzPK.get()).getHitRect(rect);
                    if (gMtmhHQ.itemView.getLocalVisibleRect(rect)) {
                        Iterator it3 = this.njNibPNp.iterator();
                        int i10 = -1;
                        while (it3.hasNext()) {
                            i10++;
                            if (((View) it3.next()).getId().longValue() == view.getId().longValue()) {
                                break;
                            }
                        }
                        this.dNE3s.put(Integer.valueOf(i10), Boolean.TRUE);
                        this.bBHqyf.fireImpression(view, i10);
                        it2.remove();
                    }
                }
            }
        }
    }

    public void rtsRj() {
        Map map = this.dNE3s;
        if (map != null) {
            map.clear();
            this.dNE3s = null;
        }
        Map map2 = this.i2VlO;
        if (map2 != null) {
            map2.clear();
            this.i2VlO = null;
        }
        Map map3 = this.zigsCJW;
        if (map3 != null) {
            map3.clear();
            this.zigsCJW = null;
        }
        Map map4 = this.ca3iT;
        if (map4 != null) {
            map4.clear();
            this.ca3iT = null;
        }
    }
}
