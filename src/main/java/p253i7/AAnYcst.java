package p253i7;

import kotlin.jvm.internal.Intrinsics;
import p345l7.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public final MY3jR aXYSYCVY;
    public final p376m7.MY3jR eszJ2B0a;

    public AAnYcst(p376m7.MY3jR taskPilotJob, MY3jR existingWorkPolicy) {
        Intrinsics.checkNotNullParameter(taskPilotJob, "taskPilotJob");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        this.eszJ2B0a = taskPilotJob;
        this.aXYSYCVY = existingWorkPolicy;
    }

    public final p376m7.MY3jR aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY;
    }

    public final MY3jR eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "TaskEnqueueSpec(taskPilotJob=" + this.eszJ2B0a + ", existingWorkPolicy=" + this.aXYSYCVY + ")";
    }
}
