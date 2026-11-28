package net.one97.storefront.utils;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.reco.RecoDismissModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.SFResponse;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ValidateViewResponse {
    private static final int DEFAULT_MULTIPLIER = 4;
    private static final Map<Integer, Boolean> IS_VALID_STATUS_CODE;

    static {
        HashMap map = new HashMap();
        Boolean bool = Boolean.TRUE;
        map.put(2, bool);
        map.put(5, bool);
        map.put(6, bool);
        map.put(9, bool);
        map.put(13, bool);
        map.put(15, bool);
        map.put(16, bool);
        map.put(17, bool);
        map.put(22, bool);
        map.put(23, bool);
        map.put(24, bool);
        map.put(25, bool);
        map.put(26, bool);
        map.put(27, bool);
        map.put(30, bool);
        map.put(118, bool);
        map.put(119, bool);
        map.put(123, bool);
        map.put(Integer.valueOf(p497q7.SFMiYa.REQUEST_CODE_CAMERA_UPLOAD), bool);
        map.put(Integer.valueOf(p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY), bool);
        map.put(216, bool);
        map.put(219, bool);
        map.put(Integer.valueOf(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS), bool);
        map.put(Integer.valueOf(Constants.EASY_PAY_MINIMIZE_ASSIST), bool);
        map.put(223, bool);
        map.put(224, bool);
        map.put(226, bool);
        map.put(228, bool);
        map.put(229, bool);
        map.put(230, bool);
        map.put(231, bool);
        map.put(239, bool);
        map.put(240, bool);
        map.put(241, bool);
        IS_VALID_STATUS_CODE = map;
    }

    private ValidateViewResponse() {
    }

    public static void addToRecoList(RecoDismissModel recoDismissModel) {
        ArrayList<RecoDismissModel> recoList = getRecoList();
        ArrayList arrayList = new ArrayList();
        arrayList.add(recoDismissModel);
        arrayList.addAll(recoList);
        setRecoList(arrayList);
    }

    public static int getColumnMultiplier(Item item) {
        return (item == null || !ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID.equalsIgnoreCase(item.getParentType())) ? 4 : 3;
    }

    public static List<Item> getList(Context context, View view) {
        return (view.getItems() == null || view.getItems().size() == 0) ? new ArrayList() : view.getItems();
    }

    public static ArrayList<RecoDismissModel> getRecoList() {
        ArrayList<RecoDismissModel> arrayList = new ArrayList<>();
        String strBsO5Vo = C6.AAnYcst.mTWLV(SFArtifact.getInstance().getContext().getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).bsO5Vo(SFConstants.DISMISS_RECO_LIST, "", false);
        if (!strBsO5Vo.isEmpty()) {
            arrayList = (ArrayList) new Gson().fromJson(strBsO5Vo, new TypeToken<List<RecoDismissModel>>() { // from class: net.one97.storefront.utils.ValidateViewResponse.1
            }.getType());
            ArrayList arrayList2 = new ArrayList();
            for (RecoDismissModel recoDismissModel : arrayList) {
                if (recoDismissModel.getTime() < System.currentTimeMillis()) {
                    arrayList2.add(recoDismissModel);
                }
            }
            arrayList.removeAll(arrayList2);
            setRecoList(arrayList);
        }
        return arrayList;
    }

    public static <T> boolean isCollectionEmpty(Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean isValidView(View view) {
        return (view == null || view.getItems() == null || view.getItems().size() == 0 || ViewHolderFactory.parseViewType(view.getType()) == 0) ? false : true;
    }

    private static boolean isValidViewResponse(View view) {
        List<Item> items = view.getItems();
        if (items != null && !items.isEmpty()) {
            String type = view.getType();
            type.getClass();
            switch (type) {
                case "banner_3xn_home":
                case "banner-3xn":
                    if (items.size() > view.getMinItemSize(ViewHolderFactory.TYPE_BANNER_3XN)) {
                        return true;
                    }
                    break;
                case "banner-2xn":
                    return items.size() > view.getMinItemSize(ViewHolderFactory.TYPE_BANNER_2XN);
                case "smart-icon-group-grid":
                    return items.size() > view.getMinItemSize(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID);
                default:
                    return true;
            }
        }
        return false;
    }

    public static void maintainSFViewList(List<Page> list) {
        int iIndexOf = list.indexOf(Page.getDummyPage(ViewHolderFactory.TYPE_ITEM_TABBED));
        if (iIndexOf != -1) {
            Page page = list.get(iIndexOf);
            list.remove(iIndexOf);
            list.add(list.size(), page);
        }
    }

    public static void sanitizeInvalidOrder(List<Item> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10) != null && list.get(i10).getStatusCode().intValue() > 0 && IS_VALID_STATUS_CODE.get(list.get(i10).getStatusCode()) == null) {
                list.remove(i10);
            }
        }
    }

    public static boolean sanitizeSFResponse(List<Page> list, SFResponse sFResponse) {
        Iterator<Page> it2 = list.iterator();
        while (it2.hasNext()) {
            Page next = it2.next();
            if (next != null && next.getViews() != null && next.getViews().size() != 0 && next.getViews().get(0) != null) {
                int viewType = ViewHolderFactory.parseViewType(next.getViews().get(0).getType());
                List<Item> list2 = next.getViews().get(0).mItems;
                if (viewType == 0 || list2 == null || list2.size() == 0 || !isValidViewResponse(next.getViews().get(0))) {
                    it2.remove();
                } else if (list2.size() > 0) {
                    next.getViews().get(0).setItemData(false);
                }
            }
        }
        return false;
    }

    public static <T> void setRecoList(ArrayList<T> arrayList) {
        C6.AAnYcst.mTWLV(SFArtifact.getInstance().getContext().getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).wtGiK9b(SFConstants.DISMISS_RECO_LIST, new Gson().toJson(arrayList), false);
    }

    @ExcludeFromJacocoGeneratedReport
    private static Boolean validateBanner2xn(View view, androidx.databinding.VI3TfJlk vI3TfJlk) {
        if (view.mItems.size() <= view.getMinItemSize(ViewHolderFactory.TYPE_BANNER_2XN)) {
            vI3TfJlk.getRoot().setVisibility(8);
            return Boolean.FALSE;
        }
        if (view.mItems.size() % 2 != 0) {
            List<Item> list = view.mItems;
            list.remove(list.size() - 1);
        }
        view.setItems(new ArrayList(view.mItems));
        return Boolean.TRUE;
    }

    @ExcludeFromJacocoGeneratedReport
    private static boolean validateBanner3xn(View view, androidx.databinding.VI3TfJlk vI3TfJlk) {
        if (view.getType().equals(ViewHolderFactory.TYPE_BANNER_3XN) || ViewHolderFactory.TYPE_BANNER_3XN_HOME.equalsIgnoreCase(view.getType())) {
            if (view.mItems.size() <= view.getMinItemSize(ViewHolderFactory.TYPE_BANNER_3XN)) {
                vI3TfJlk.getRoot().setVisibility(8);
                return false;
            }
            if (ViewHolderFactory.TYPE_BANNER_3XN.equalsIgnoreCase(view.getType())) {
                if (view.mItems.size() % 3 == 1) {
                    List<Item> list = view.mItems;
                    list.remove(list.size() - 1);
                } else if (view.mItems.size() % 3 == 2) {
                    List<Item> list2 = view.mItems;
                    list2.remove(list2.size() - 1);
                    List<Item> list3 = view.mItems;
                    list3.remove(list3.size() - 2);
                }
                view.setItems(new ArrayList(view.mItems));
            }
        }
        return true;
    }

    @ExcludeFromJacocoGeneratedReport
    public static boolean validateData(View view, androidx.databinding.VI3TfJlk vI3TfJlk) {
        if (view.getItems() != null && view.getItems().size() == 0) {
            vI3TfJlk.getRoot().setVisibility(8);
            android.view.View root = vI3TfJlk.getRoot();
            int i10 = R.id.viewName;
            if (root.findViewById(i10) != null) {
                vI3TfJlk.getRoot().findViewById(i10).setVisibility(8);
            }
            return false;
        }
        String type = view.getType();
        type.getClass();
        switch (type) {
            case "banner-2xn":
                return validateBanner2xn(view, vI3TfJlk).booleanValue();
            case "banner-3xn":
                return validateBanner3xn(view, vI3TfJlk);
            case "smart-icon-group-grid":
                return validateGroupgriditems(view, vI3TfJlk);
            default:
                return true;
        }
    }

    @ExcludeFromJacocoGeneratedReport
    private static boolean validateGroupgriditems(View view, androidx.databinding.VI3TfJlk vI3TfJlk) {
        if (!view.getType().equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID) || view.mItems.size() != 0) {
            return true;
        }
        vI3TfJlk.getRoot().setVisibility(8);
        return false;
    }
}
