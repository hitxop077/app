package Zp;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst implements Serializable {
    public static final int $stable = 0;
    private final Object fifth;
    private final Object first;
    private final Object fourth;
    private final Object second;
    private final Object third;

    public AAnYcst(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.first = obj;
        this.second = obj2;
        this.third = obj3;
        this.fourth = obj4;
        this.fifth = obj5;
    }

    public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10, Object obj6) {
        if ((i10 & 1) != 0) {
            obj = aAnYcst.first;
        }
        if ((i10 & 2) != 0) {
            obj2 = aAnYcst.second;
        }
        if ((i10 & 4) != 0) {
            obj3 = aAnYcst.third;
        }
        if ((i10 & 8) != 0) {
            obj4 = aAnYcst.fourth;
        }
        if ((i10 & 16) != 0) {
            obj5 = aAnYcst.fifth;
        }
        Object obj7 = obj5;
        Object obj8 = obj3;
        return aAnYcst.copy(obj, obj2, obj8, obj4, obj7);
    }

    public final Object component1() {
        return this.first;
    }

    public final Object component2() {
        return this.second;
    }

    public final Object component3() {
        return this.third;
    }

    public final Object component4() {
        return this.fourth;
    }

    public final Object component5() {
        return this.fifth;
    }

    public final AAnYcst copy(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return new AAnYcst(obj, obj2, obj3, obj4, obj5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.first, aAnYcst.first) && Intrinsics.areEqual(this.second, aAnYcst.second) && Intrinsics.areEqual(this.third, aAnYcst.third) && Intrinsics.areEqual(this.fourth, aAnYcst.fourth) && Intrinsics.areEqual(this.fifth, aAnYcst.fifth);
    }

    public final Object getFifth() {
        return this.fifth;
    }

    public final Object getFirst() {
        return this.first;
    }

    public final Object getFourth() {
        return this.fourth;
    }

    public final Object getSecond() {
        return this.second;
    }

    public final Object getThird() {
        return this.third;
    }

    public int hashCode() {
        Object obj = this.first;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.second;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.third;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        Object obj4 = this.fourth;
        int iHashCode4 = (iHashCode3 + (obj4 == null ? 0 : obj4.hashCode())) * 31;
        Object obj5 = this.fifth;
        return iHashCode4 + (obj5 != null ? obj5.hashCode() : 0);
    }

    public String toString() {
        return "(" + this.first + ", " + this.second + ", " + this.third + ", " + this.fourth + ")";
    }
}
