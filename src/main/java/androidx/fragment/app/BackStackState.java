package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new MY3jR();
    public final List njNibPNp;
    public final List vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public BackStackState[] newArray(int i10) {
            return new BackStackState[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public BackStackState createFromParcel(Parcel parcel) {
            return new BackStackState(parcel);
        }
    }

    public BackStackState(List list, List list2) {
        this.njNibPNp = list;
        this.vo5p9AUA = list2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List eszJ2B0a(FragmentManager fragmentManager, Map map) {
        HashMap map2 = new HashMap(this.njNibPNp.size());
        for (String str : this.njNibPNp) {
            Fragment fragment = (Fragment) map.get(str);
            if (fragment != null) {
                map2.put(fragment.mWho, fragment);
            } else {
                Bundle bundleNyeBEo = fragmentManager.rE2D9ww().nyeBEo(str, null);
                if (bundleNyeBEo != null) {
                    ClassLoader classLoader = fragmentManager.gGesuy64().osx7Pl0E().getClassLoader();
                    Fragment fragmentEszJ2B0a = ((FragmentState) bundleNyeBEo.getParcelable("state")).eszJ2B0a(fragmentManager.nZaGFW(), classLoader);
                    fragmentEszJ2B0a.mSavedFragmentState = bundleNyeBEo;
                    if (bundleNyeBEo.getBundle("savedInstanceState") == null) {
                        fragmentEszJ2B0a.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle = bundleNyeBEo.getBundle("arguments");
                    if (bundle != null) {
                        bundle.setClassLoader(classLoader);
                    }
                    fragmentEszJ2B0a.setArguments(bundle);
                    map2.put(fragmentEszJ2B0a.mWho, fragmentEszJ2B0a);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.vo5p9AUA.iterator();
        while (it2.hasNext()) {
            arrayList.add(((BackStackRecordState) it2.next()).eLbhX59K(fragmentManager, map2));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.njNibPNp);
        parcel.writeTypedList(this.vo5p9AUA);
    }

    public BackStackState(Parcel parcel) {
        this.njNibPNp = parcel.createStringArrayList();
        this.vo5p9AUA = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }
}
