package p763z6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final List eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 aXYSYCVY() {
            return new RFQ3AA8(CollectionsKt.listOf((Object[]) new String[]{".*Adreno.*[6-8][0-9][0-9].*", ".*Adreno.*5[3-9][0-9].*", ".*Mali-G7[0-9].*", ".*Mali-G8[0-9].*", ".*Mali-G9[0-9].*", ".*Mali-T8[8-9][0-9].*", ".*Immortalis.*", ".*PowerVR.*GT[7-9].*", ".*PowerVR.*XT.*"}), CollectionsKt.listOf((Object[]) new String[]{".*Adreno.*[4-5][0-5][0-9].*", ".*Mali-G[3-6][0-9].*", ".*Mali-T7[6-8][0-9].*", ".*PowerVR.*GE.*", ".*PowerVR.*GM.*"}), CollectionsKt.listOf((Object[]) new String[]{".*Adreno.*[3-4][0-2][0-9].*", ".*Mali-[4-5][0-9][0-9].*", ".*Mali-T6[0-5][0-9].*", ".*PowerVR.*SGX.*", ".*VideoCore.*"}));
        }

        public final RFQ3AA8 eszJ2B0a(String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                JSONObject jSONObject = new JSONObject(jsonString);
                JSONArray jSONArray = jSONObject.getJSONArray("high");
                IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it2 = intRangeUntil.iterator();
                while (it2.hasNext()) {
                    arrayList.add(jSONArray.getString(((IntIterator) it2).nextInt()));
                }
                JSONArray jSONArray2 = jSONObject.getJSONArray("average");
                IntRange intRangeUntil2 = RangesKt.until(0, jSONArray2.length());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
                Iterator<Integer> it3 = intRangeUntil2.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(jSONArray2.getString(((IntIterator) it3).nextInt()));
                }
                JSONArray jSONArray3 = jSONObject.getJSONArray("low");
                IntRange intRangeUntil3 = RangesKt.until(0, jSONArray3.length());
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil3, 10));
                Iterator<Integer> it4 = intRangeUntil3.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(jSONArray3.getString(((IntIterator) it4).nextInt()));
                }
                return new RFQ3AA8(arrayList, arrayList2, arrayList3);
            } catch (Exception unused) {
                return null;
            }
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(List high, List average, List low) {
        Intrinsics.checkNotNullParameter(high, "high");
        Intrinsics.checkNotNullParameter(average, "average");
        Intrinsics.checkNotNullParameter(low, "low");
        this.eszJ2B0a = high;
        this.aXYSYCVY = average;
        this.eLbhX59K = low;
    }

    public final List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final List eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
    }

    public final List eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "GPUConfig(high=" + this.eszJ2B0a + ", average=" + this.aXYSYCVY + ", low=" + this.eLbhX59K + ")";
    }
}
