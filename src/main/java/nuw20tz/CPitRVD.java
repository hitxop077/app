package nuw20tz;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CPitRVD extends IGmZk {
    public final boolean zPJpxWz;

    public /* synthetic */ CPitRVD(List list, OTtpwH oTtpwH, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : oTtpwH, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    @Override // nuw20tz.IGmZk
    public boolean uTIfLNK0() {
        return this.zPJpxWz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CPitRVD(List useCases, OTtpwH oTtpwH, List effects) {
        super(useCases, oTtpwH, effects, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.zPJpxWz = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CPitRVD(UhFXwfhx useCaseGroup) {
        Intrinsics.checkNotNullParameter(useCaseGroup, "useCaseGroup");
        List listAXYSYCVY = useCaseGroup.aXYSYCVY();
        Intrinsics.checkNotNullExpressionValue(listAXYSYCVY, "getUseCases(...)");
        OTtpwH oTtpwHELbhX59K = useCaseGroup.eLbhX59K();
        List listEszJ2B0a = useCaseGroup.eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(listEszJ2B0a, "getEffects(...)");
        this(listAXYSYCVY, oTtpwHELbhX59K, listEszJ2B0a);
    }
}
