package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003:\u0001\u0013B\u001d\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/ParcelableSnapshotMutableState;", "T", "Landroidx/compose/runtime/S9Hj6Bxi;", "Landroid/os/Parcelable;", "value", "Landroidx/compose/runtime/KeEzd6Yp;", "policy", "<init>", "(Ljava/lang/Object;Landroidx/compose/runtime/KeEzd6Yp;)V", "Landroid/os/Parcel;", "parcel", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "zYD7SXW6", "AAnYcst", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ParcelableSnapshotMutableState<T> extends S9Hj6Bxi implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableState<Object>> CREATOR = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Parcelable.ClassLoaderCreator {
        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public ParcelableSnapshotMutableState createFromParcel(Parcel parcel, ClassLoader classLoader) {
            KeEzd6Yp keEzd6YpQLLw0g;
            if (classLoader == null) {
                classLoader = MY3jR.class.getClassLoader();
            }
            Object value = parcel.readValue(classLoader);
            int i10 = parcel.readInt();
            if (i10 == 0) {
                keEzd6YpQLLw0g = SvaBAkIt.qLLw0g();
            } else if (i10 == 1) {
                keEzd6YpQLLw0g = SvaBAkIt.oyaOvpOs();
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("Unsupported MutableState policy " + i10 + " was restored");
                }
                keEzd6YpQLLw0g = SvaBAkIt.rJCQt16();
            }
            return new ParcelableSnapshotMutableState(value, keEzd6YpQLLw0g);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public ParcelableSnapshotMutableState[] newArray(int i10) {
            return new ParcelableSnapshotMutableState[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ParcelableSnapshotMutableState createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }
    }

    public ParcelableSnapshotMutableState(Object obj, KeEzd6Yp keEzd6Yp) {
        super(obj, keEzd6Yp);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        int i10;
        parcel.writeValue(getValue());
        KeEzd6Yp keEzd6YpELbhX59K = eLbhX59K();
        if (Intrinsics.areEqual(keEzd6YpELbhX59K, SvaBAkIt.qLLw0g())) {
            i10 = 0;
        } else if (Intrinsics.areEqual(keEzd6YpELbhX59K, SvaBAkIt.oyaOvpOs())) {
            i10 = 1;
        } else {
            if (!Intrinsics.areEqual(keEzd6YpELbhX59K, SvaBAkIt.rJCQt16())) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i10 = 2;
        }
        parcel.writeInt(i10);
    }
}
