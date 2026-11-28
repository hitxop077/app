package kotlinx.serialization.json.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class UjGBKKw extends RFQ3AA8 {
    public final JsonObject oZ7qYn;
    public boolean qLLw0g;
    public final Ab.XbU7b rjljd6i;
    public int zPJpxWz;

    public /* synthetic */ UjGBKKw(Db.AAnYcst aAnYcst, JsonObject jsonObject, String str, Ab.XbU7b xbU7b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, jsonObject, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : xbU7b);
    }

    @Override // kotlinx.serialization.json.internal.RFQ3AA8, Bb.RFQ3AA8
    public void aXYSYCVY(Ab.XbU7b descriptor) {
        Set setPlus;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (GMtmhHQ.uTIfLNK0(descriptor, zDWsfFRp()) || (descriptor.getKind() instanceof Ab.LNd998w)) {
            return;
        }
        GMtmhHQ.uYRSwDm(descriptor, zDWsfFRp());
        if (this.dUI84.yxejkub()) {
            Set setEszJ2B0a = Cb.I1KGSb0S.eszJ2B0a(descriptor);
            Map map = (Map) Db.ZKBAd.eszJ2B0a(zDWsfFRp()).eszJ2B0a(descriptor, GMtmhHQ.dUI84());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = SetsKt.emptySet();
            }
            setPlus = SetsKt.plus(setEszJ2B0a, (Iterable) setKeySet);
        } else {
            setPlus = Cb.I1KGSb0S.eszJ2B0a(descriptor);
        }
        for (String str : sgCXktTD().keySet()) {
            if (!setPlus.contains(str) && !Intrinsics.areEqual(str, aB0u11())) {
                throw AliKj1I.ivfTYNl(-1, "Encountered an unknown key '" + str + "' at element: " + supclA() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) AliKj1I.zPJpxWz(sgCXktTD().toString(), 0, 1, null)));
            }
        }
    }

    public int c1pvtY(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        while (this.zPJpxWz < descriptor.ivfTYNl()) {
            int i10 = this.zPJpxWz;
            this.zPJpxWz = i10 + 1;
            String strAkPTh9t = akPTh9t(descriptor, i10);
            int i11 = this.zPJpxWz - 1;
            this.qLLw0g = false;
            if (sgCXktTD().containsKey(strAkPTh9t) || gGesuy64(descriptor, i11)) {
                if (this.dUI84.dUI84()) {
                    Db.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
                    boolean zRjljd6i = descriptor.rjljd6i(i11);
                    Ab.XbU7b xbU7bZDWsfFRp = descriptor.zDWsfFRp(i11);
                    if (!zRjljd6i || xbU7bZDWsfFRp.aXYSYCVY() || !(rE2D9ww(strAkPTh9t) instanceof JsonNull)) {
                        if (Intrinsics.areEqual(xbU7bZDWsfFRp.getKind(), Ab.VVpVRy.AAnYcst.eszJ2B0a)) {
                            if (xbU7bZDWsfFRp.aXYSYCVY() && (rE2D9ww(strAkPTh9t) instanceof JsonNull)) {
                                return i11;
                            }
                            JsonElement jsonElementRE2D9ww = rE2D9ww(strAkPTh9t);
                            JsonPrimitive jsonPrimitive = jsonElementRE2D9ww instanceof JsonPrimitive ? (JsonPrimitive) jsonElementRE2D9ww : null;
                            String strDUI84 = jsonPrimitive != null ? Db.JQAVH.dUI84(jsonPrimitive) : null;
                            if (strDUI84 == null) {
                                return i11;
                            }
                            int iRjljd6i = GMtmhHQ.rjljd6i(xbU7bZDWsfFRp, aAnYcstZDWsfFRp, strDUI84);
                            boolean z10 = !aAnYcstZDWsfFRp.osx7Pl0E().zPJpxWz() && xbU7bZDWsfFRp.aXYSYCVY();
                            if (iRjljd6i != -3 || ((!zRjljd6i && !z10) || gGesuy64(descriptor, i11))) {
                            }
                        }
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.RFQ3AA8
    public JsonElement e13FQ6(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (JsonElement) MapsKt.getValue(sgCXktTD(), tag);
    }

    @Override // kotlinx.serialization.json.internal.RFQ3AA8, Bb.N1vNRFSd
    public Bb.RFQ3AA8 eLbhX59K(Ab.XbU7b descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor != this.rjljd6i) {
            return super.eLbhX59K(descriptor);
        }
        Db.AAnYcst aAnYcstZDWsfFRp = zDWsfFRp();
        JsonElement jsonElementAjI4U = ajI4U();
        String strOZ7qYn = this.rjljd6i.oZ7qYn();
        if (jsonElementAjI4U instanceof JsonObject) {
            return new UjGBKKw(aAnYcstZDWsfFRp, (JsonObject) jsonElementAjI4U, aB0u11(), this.rjljd6i);
        }
        throw AliKj1I.osx7Pl0E(-1, "Expected " + Reflection.getOrCreateKotlinClass(JsonObject.class).getSimpleName() + ", but had " + Reflection.getOrCreateKotlinClass(jsonElementAjI4U.getClass()).getSimpleName() + " as the serialized body of " + strOZ7qYn + " at element: " + supclA(), jsonElementAjI4U.toString());
    }

    @Override // kotlinx.serialization.json.internal.RFQ3AA8, Bb.N1vNRFSd
    public boolean egsKh() {
        return !this.qLLw0g && super.egsKh();
    }

    public final boolean gGesuy64(Ab.XbU7b xbU7b, int i10) {
        boolean z10 = (zDWsfFRp().osx7Pl0E().zPJpxWz() || xbU7b.rjljd6i(i10) || !xbU7b.zDWsfFRp(i10).aXYSYCVY()) ? false : true;
        this.qLLw0g = z10;
        return z10;
    }

    @Override // kotlinx.serialization.json.internal.RFQ3AA8
    /* JADX INFO: renamed from: oG3PNj */
    public JsonObject sgCXktTD() {
        return this.oZ7qYn;
    }

    public final JsonElement rE2D9ww(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (JsonElement) sgCXktTD().get(tag);
    }

    @Override // Cb.Kuh1mAB7
    public String zlPyDfl(Ab.XbU7b descriptor, int i10) {
        Object next;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        GMtmhHQ.uYRSwDm(descriptor, zDWsfFRp());
        String strOsx7Pl0E = descriptor.osx7Pl0E(i10);
        if (!this.dUI84.yxejkub() || sgCXktTD().keySet().contains(strOsx7Pl0E)) {
            return strOsx7Pl0E;
        }
        Map mapIvfTYNl = GMtmhHQ.ivfTYNl(zDWsfFRp(), descriptor);
        Iterator<T> it2 = sgCXktTD().keySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            Integer num = (Integer) mapIvfTYNl.get((String) next);
            if (num != null && num.intValue() == i10) {
                break;
            }
        }
        String str = (String) next;
        return str != null ? str : strOsx7Pl0E;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjGBKKw(Db.AAnYcst json, JsonObject value, String str, Ab.XbU7b xbU7b) {
        super(json, value, str, null);
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(value, "value");
        this.oZ7qYn = value;
        this.rjljd6i = xbU7b;
    }
}
