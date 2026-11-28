package nuw20tz;

import android.util.Range;
import androidx.camera.core.impl.GAJbYy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class IGmZk {
    public final List aXYSYCVY;
    public final int dUI84;
    public final Range eLbhX59K;
    public final OTtpwH eszJ2B0a;
    public final List ivfTYNl;
    public wodoxfe.MY3jR oZ7qYn;
    public final List osx7Pl0E;
    public Executor rjljd6i;
    public final Set zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[fvzau.AAnYcst.values().length];
            try {
                iArr[fvzau.AAnYcst.DYNAMIC_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fvzau.AAnYcst.FPS_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[fvzau.AAnYcst.VIDEO_STABILIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[fvzau.AAnYcst.IMAGE_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public IGmZk(List useCases, OTtpwH oTtpwH, List effects, Range frameRateRange, Set requiredFeatureGroup, List preferredFeatureGroup) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(frameRateRange, "frameRateRange");
        Intrinsics.checkNotNullParameter(requiredFeatureGroup, "requiredFeatureGroup");
        Intrinsics.checkNotNullParameter(preferredFeatureGroup, "preferredFeatureGroup");
        this.eszJ2B0a = oTtpwH;
        this.aXYSYCVY = effects;
        this.eLbhX59K = frameRateRange;
        this.zDWsfFRp = requiredFeatureGroup;
        this.ivfTYNl = preferredFeatureGroup;
        this.osx7Pl0E = CollectionsKt.distinct(useCases);
        this.oZ7qYn = new wodoxfe.MY3jR() { // from class: nuw20tz.PI2oT3rO
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                IGmZk.aXYSYCVY((Set) obj);
            }
        };
        ScheduledExecutorService scheduledExecutorServiceZDWsfFRp = dqrdahh.MY3jR.zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceZDWsfFRp, "mainThreadExecutor(...)");
        this.rjljd6i = scheduledExecutorServiceZDWsfFRp;
        mTWLV();
        yxejkub();
    }

    public final List dUI84() {
        return this.ivfTYNl;
    }

    public final List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final Executor ivfTYNl() {
        return this.rjljd6i;
    }

    public final void mTWLV() {
        if (Intrinsics.areEqual(this.eLbhX59K, GAJbYy.eszJ2B0a)) {
            return;
        }
        Iterator it2 = this.osx7Pl0E.iterator();
        while (it2.hasNext()) {
            if (((Sk4GIh) it2.next()).ivfTYNl().oqgjooY()) {
                throw new IllegalArgumentException("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
            }
        }
    }

    public final Set oZ7qYn() {
        return this.zDWsfFRp;
    }

    public final Range osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final OTtpwH q1ORKN() {
        return this.eszJ2B0a;
    }

    public final List qLLw0g() {
        return this.osx7Pl0E;
    }

    public final void rJCQt16() {
        Set set = this.zDWsfFRp;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            arrayList.add(((j0ovot.AAnYcst) it2.next()).eLbhX59K());
        }
        for (fvzau.AAnYcst aAnYcst : CollectionsKt.distinct(arrayList)) {
            Set set2 = this.zDWsfFRp;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set2) {
                if (((j0ovot.AAnYcst) obj).eLbhX59K() == aAnYcst) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() > 1) {
                throw new IllegalArgumentException(("requiredFeatures has conflicting feature values: " + arrayList2).toString());
            }
        }
    }

    public int rjljd6i() {
        return this.dUI84;
    }

    public abstract boolean uTIfLNK0();

    public final void uYRSwDm(Sk4GIh sk4GIh) {
        String str;
        String str2;
        String str3;
        String strZPJpxWz = zPJpxWz(sk4GIh);
        fvzau.AAnYcst aAnYcstEszJ2B0a = knkelhif.RFQ3AA8.Companion.eszJ2B0a(sk4GIh);
        if (aAnYcstEszJ2B0a == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("A ");
        Intrinsics.checkNotNull(aAnYcstEszJ2B0a);
        sb2.append(aAnYcstEszJ2B0a.name());
        sb2.append(" value is set to ");
        sb2.append(strZPJpxWz);
        sb2.append(" despite using feature groups. Do not use APIs like ");
        sb2.append(strZPJpxWz);
        sb2.append(".Builder.");
        int[] iArr = MY3jR.eszJ2B0a;
        int i10 = iArr[aAnYcstEszJ2B0a.ordinal()];
        if (i10 == 1) {
            str = "setDynamicRange";
        } else if (i10 == 2) {
            str = "setTargetFrameRateRange";
        } else if (i10 == 3) {
            str = o6e1e5.XbU7b.dhljW(sk4GIh) ? "setVideoStabilizationEnabled" : "setPreviewStabilizationEnabled";
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "setOutputFormat";
        }
        sb2.append(str);
        sb2.append(" while using feature groups. If ");
        int i11 = iArr[aAnYcstEszJ2B0a.ordinal()];
        if (i11 == 1) {
            str2 = "HDR";
        } else if (i11 == 2) {
            str2 = "60 FPS";
        } else if (i11 == 3) {
            str2 = "stabilization";
        } else {
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "JPEG_R output format";
        }
        sb2.append(str2);
        sb2.append(" is required, instead set ");
        int i12 = iArr[aAnYcstEszJ2B0a.ordinal()];
        if (i12 == 1) {
            str3 = "GroupableFeature.HDR_HLG10";
        } else if (i12 == 2) {
            str3 = "GroupableFeature.FPS_60";
        } else if (i12 == 3) {
            str3 = "GroupableFeature.PREVIEW_STABILIZATION";
        } else {
            if (i12 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str3 = "GroupableFeature.IMAGE_ULTRA_HDR";
        }
        sb2.append(str3);
        sb2.append(" as either a required or preferred feature.");
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    public final void yxejkub() {
        if (this.zDWsfFRp.isEmpty() && this.ivfTYNl.isEmpty()) {
            return;
        }
        rJCQt16();
        if (CollectionsKt.distinct(this.ivfTYNl).size() != this.ivfTYNl.size()) {
            throw new IllegalArgumentException(("Duplicate values in preferredFeatures(" + this.ivfTYNl + ')').toString());
        }
        Set setIntersect = CollectionsKt.intersect(this.zDWsfFRp, this.ivfTYNl);
        if (!setIntersect.isEmpty()) {
            throw new IllegalArgumentException(("requiredFeatures and preferredFeatures have duplicate values: " + setIntersect).toString());
        }
        for (Sk4GIh sk4GIh : this.osx7Pl0E) {
            if (knkelhif.RFQ3AA8.Companion.eLbhX59K(sk4GIh) == knkelhif.RFQ3AA8.UNDEFINED) {
                throw new IllegalArgumentException((sk4GIh + " is not supported with feature group").toString());
            }
            uYRSwDm(sk4GIh);
        }
        if (!this.aXYSYCVY.isEmpty()) {
            throw new IllegalArgumentException("Effects aren't supported with feature group yet");
        }
    }

    public final wodoxfe.MY3jR zDWsfFRp() {
        return this.oZ7qYn;
    }

    public final String zPJpxWz(Sk4GIh sk4GIh) {
        if (sk4GIh instanceof HUwff) {
            return "Preview";
        }
        if (sk4GIh instanceof B7egvu) {
            return "ImageCapture";
        }
        if (sk4GIh instanceof CWlPQz9u) {
            return "ImageAnalysis";
        }
        return o6e1e5.XbU7b.dhljW(sk4GIh) ? "VideoCapture" : "UseCase";
    }

    public /* synthetic */ IGmZk(List list, OTtpwH oTtpwH, List list2, Range range, Set set, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : oTtpwH, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list2, (i10 & 8) != 0 ? GAJbYy.eszJ2B0a : range, (i10 & 16) != 0 ? SetsKt.emptySet() : set, (i10 & 32) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public static final void aXYSYCVY(Set set) {
    }
}
