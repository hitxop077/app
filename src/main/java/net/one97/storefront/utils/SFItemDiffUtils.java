package net.one97.storefront.utils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ8\u0010\f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\nJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0002\b\u0012J#\u0010\u0013\u001a\u00020\b2\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0015\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nH\u0000¢\u0006\u0002\b\u001aJ#\u0010\u001b\u001a\u00020\b2\u0012\u0010\u001c\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u001d\u0010\u0016J\u0018\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0007J\u0018\u0010\"\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0007J\u001d\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020#2\u0006\u0010!\u001a\u00020#H\u0001¢\u0006\u0002\b$J\u0018\u0010%\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0007J\u001d\u0010%\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020#2\u0006\u0010!\u001a\u00020#H\u0001¢\u0006\u0002\b&J\u0012\u0010'\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0007J\u0012\u0010(\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0007J\u000e\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\bJ\u001a\u0010+\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 J\u0016\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020#¨\u0006."}, d2 = {"Lnet/one97/storefront/utils/SFItemDiffUtils;", "", "<init>", "()V", "getViewId", "", "viewId", "pos", "", "title", "", "getAsciiViewId", "getAsciiItemId", "subtitle", "name", "url", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "getAscii", "getAscii$storefront_release", "hash", "values", "", "([Ljava/lang/Object;)I", "canStringBeConvertedToFloat", "", "value", "canStringBeConvertedToFloat$storefront_release", "hashCode", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "hashCode$storefront_release", "areItemsSame", "oldItem", "Lnet/one97/storefront/modal/sfcommon/Item;", "newItem", "isNoGAUpdate", "Lnet/one97/storefront/modal/sfcommon/View;", "areItemsSame$storefront_release", "areUIComponentSame", "areUIComponentSame$storefront_release", "getImageDownloadState", "getViewportPosition", "imageDownloadStateToString", "state", "isImageDownloaded", "oldView", "newView", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFItemDiffUtils {
    public static final int $stable = 0;
    public static final SFItemDiffUtils INSTANCE = new SFItemDiffUtils();

    private SFItemDiffUtils() {
    }

    @JvmStatic
    public static final boolean areItemsSame(Item oldItem, Item newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return areUIComponentSame(oldItem, newItem) && isNoGAUpdate(oldItem, newItem) && INSTANCE.isImageDownloaded(oldItem, newItem);
    }

    @JvmStatic
    public static final boolean areUIComponentSame(Item oldItem, Item newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (oldItem == newItem) {
            return oldItem.isSameObjUpdated(newItem);
        }
        return oldItem.hashCode() == newItem.hashCode();
    }

    @JvmStatic
    public static final boolean areUIComponentSame$storefront_release(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.getComputedHash() == newItem.getComputedHash();
    }

    @JvmStatic
    public static final int getImageDownloadState(Object value) {
        if (value instanceof Integer) {
            return ((Number) value).intValue();
        }
        return 1001;
    }

    @JvmStatic
    public static final int getViewportPosition(Object value) {
        if (value instanceof Integer) {
            return ((Number) value).intValue();
        }
        return -1;
    }

    @JvmStatic
    public static final boolean isNoGAUpdate(Item oldItem, Item newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        String adRequestId = oldItem.getAdRequestId();
        return (adRequestId == null || !adRequestId.equals(newItem.getAdRequestId()) || oldItem.isCacheResponse()) ? false : true;
    }

    public final boolean canStringBeConvertedToFloat$storefront_release(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            int length = value.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) value.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            Float.valueOf(value.subSequence(i10, length + 1).toString()).getClass();
            return true;
        } catch (NumberFormatException e10) {
            LogUtils.d("SFUtils", "NException: " + e10.getMessage());
            return false;
        }
    }

    public final int getAscii$storefront_release(String title) {
        byte[] bytes;
        if (title != null) {
            bytes = title.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        } else {
            bytes = null;
        }
        if (bytes == null) {
            return 0;
        }
        int i10 = 0;
        for (byte b10 : bytes) {
            i10 += b10;
        }
        return i10;
    }

    public final int getAsciiItemId(String title, String subtitle, String name, String url, String imageUrl) {
        return getAscii$storefront_release(title) + getAscii$storefront_release(subtitle) + getAscii$storefront_release(name) + getAscii$storefront_release(url) + getAscii$storefront_release(imageUrl);
    }

    public final long getAsciiViewId(long viewId, String title) {
        return viewId + ((long) getAscii$storefront_release(title));
    }

    public final long getViewId(long viewId, int pos, String title) {
        long j10 = viewId + ((long) pos);
        if (title != null) {
            char[] charArray = title.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            if (charArray != null) {
                for (char c10 : charArray) {
                    j10 += (long) c10;
                }
            }
        }
        return j10;
    }

    public final int hash(Object... values) {
        Intrinsics.checkNotNullParameter(values, "values");
        return Arrays.hashCode(values);
    }

    public final int hashCode$storefront_release(Object[] a10) {
        if (a10 == null) {
            return 0;
        }
        Iterator it2 = ArrayIteratorKt.iterator(a10);
        int iHashCode = 1;
        while (it2.hasNext()) {
            Object next = it2.next();
            iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
            LogUtils.d("SFUtils", String.valueOf(iHashCode));
        }
        LogUtils.d("SFUtils", "End");
        return iHashCode;
    }

    public final String imageDownloadStateToString(int state) {
        if (state == 1001) {
            return "pending";
        }
        if (state != 1003) {
            return state != 1004 ? SDKConstants.UNKNOWN : "failed";
        }
        return "success";
    }

    public final boolean isImageDownloaded(Item oldItem, Item newItem) {
        HashMap<Object, Object> stateMap;
        HashMap<Object, Object> stateMap2;
        HashMap<Object, Object> stateMap3;
        Object obj = 1004;
        Object obj2 = (oldItem == null || (stateMap3 = oldItem.getStateMap()) == null || !stateMap3.containsKey(SFConstants.IMAGE_STATE)) ? obj : oldItem.getStateMap().get(SFConstants.IMAGE_STATE);
        if (newItem != null && (stateMap2 = newItem.getStateMap()) != null && stateMap2.containsKey(SFConstants.IMAGE_STATE)) {
            obj = newItem.getStateMap().get(SFConstants.IMAGE_STATE);
        }
        if (Intrinsics.areEqual(obj2, obj)) {
            LogUtils.d("DiffImageCallback", "oldItemState same as new Item state " + (oldItem != null ? oldItem.getmName() : null) + " " + (newItem != null ? newItem.getmName() : null));
            return Intrinsics.areEqual(obj, (Object) 1003);
        }
        LogUtils.d("DiffImageCallback", "oldItem newItem state mismatch " + (oldItem != null ? oldItem.getmName() : null) + " " + (newItem != null ? newItem.getmName() : null));
        if (newItem != null && (stateMap = newItem.getStateMap()) != null) {
            stateMap.put(SFConstants.IMAGE_STATE, obj2);
        }
        return Intrinsics.areEqual(obj2, (Object) 1003);
    }

    @JvmStatic
    public static final boolean areItemsSame$storefront_release(View oldItem, View newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, zkhTrzmEWKTQ.ThXCjELrlBlBy);
        return areUIComponentSame$storefront_release(oldItem, newItem) && oldItem.getAdRequestId() != null && oldItem.getAdRequestId().equals(newItem.getAdRequestId()) && !oldItem.isCacheResponse();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    public final boolean isImageDownloaded(View oldView, View newView) {
        Intrinsics.checkNotNullParameter(oldView, "oldView");
        Intrinsics.checkNotNullParameter(newView, "newView");
        List<Item> items = oldView.getItems();
        int size = items != null ? items.size() : 0;
        List<Item> items2 = newView.getItems();
        if ((items2 != null ? items2.size() : 0) != size || size < 0) {
            return true;
        }
        int i10 = 0;
        boolean z10 = true;
        while (true) {
            if (z10) {
                List<Item> items3 = oldView.getItems();
                Intrinsics.checkNotNullExpressionValue(items3, "getItems(...)");
                Item item = (Item) CollectionsKt.getOrNull(items3, i10);
                List<Item> items4 = newView.getItems();
                Intrinsics.checkNotNullExpressionValue(items4, "getItems(...)");
                if (isImageDownloaded(item, (Item) CollectionsKt.getOrNull(items4, i10))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (i10 == size) {
                return z10;
            }
            i10++;
        }
    }
}
