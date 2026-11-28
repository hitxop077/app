package uted8rvi;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TabHost;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w extends androidx.fragment.app.VVpVRy {
    public RFQ3AA8 fdmP9GD;
    public List gmzPK;
    public boolean njNibPNp;
    public long[] pz7TsV;
    public List vo5p9AUA;
    public MediaInfo vskcqLTQ;
    public Dialog xINpNt2d;
    public long[] zYD7SXW6;

    @Deprecated
    public LNd998w() {
    }

    public static ArrayList dxmdhl6(List list, int i10) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            MediaTrack mediaTrack = (MediaTrack) it2.next();
            if (mediaTrack.mtvoSHYx() == i10) {
                arrayList.add(mediaTrack);
            }
        }
        return arrayList;
    }

    public static LNd998w fNlKEW8() {
        return new LNd998w();
    }

    public static /* bridge */ /* synthetic */ void lF33E(LNd998w lNd998w, Bv3FS bv3FS, Bv3FS bv3FS2) {
        if (!lNd998w.njNibPNp) {
            lNd998w.oXxpXY();
            return;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) f5zilcb.VVpVRy.uTIfLNK0(lNd998w.fdmP9GD);
        if (!rfq3aa8.qLLw0g()) {
            lNd998w.oXxpXY();
            return;
        }
        ArrayList arrayList = new ArrayList();
        MediaTrack mediaTrackEszJ2B0a = bv3FS.eszJ2B0a();
        if (mediaTrackEszJ2B0a != null && mediaTrackEszJ2B0a.yxejkub() != -1) {
            arrayList.add(Long.valueOf(mediaTrackEszJ2B0a.yxejkub()));
        }
        MediaTrack mediaTrackEszJ2B0a2 = bv3FS2.eszJ2B0a();
        if (mediaTrackEszJ2B0a2 != null) {
            arrayList.add(Long.valueOf(mediaTrackEszJ2B0a2.yxejkub()));
        }
        long[] jArr = lNd998w.zYD7SXW6;
        if (jArr != null && jArr.length > 0) {
            HashSet hashSet = new HashSet();
            Iterator it2 = lNd998w.gmzPK.iterator();
            while (it2.hasNext()) {
                hashSet.add(Long.valueOf(((MediaTrack) it2.next()).yxejkub()));
            }
            Iterator it3 = lNd998w.vo5p9AUA.iterator();
            while (it3.hasNext()) {
                hashSet.add(Long.valueOf(((MediaTrack) it3.next()).yxejkub()));
            }
            for (long j10 : jArr) {
                Long lValueOf = Long.valueOf(j10);
                if (!hashSet.contains(lValueOf)) {
                    arrayList.add(lValueOf);
                }
            }
        }
        long[] jArr2 = new long[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            jArr2[i10] = ((Long) arrayList.get(i10)).longValue();
        }
        Arrays.sort(jArr2);
        rfq3aa8.c1pvtY(jArr2);
        lNd998w.oXxpXY();
    }

    public static int wPmIc(List list, long[] jArr, int i10) {
        if (jArr != null && list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                for (long j10 : jArr) {
                    if (j10 == ((MediaTrack) list.get(i11)).yxejkub()) {
                        return i11;
                    }
                }
            }
        }
        return i10;
    }

    public final void oXxpXY() {
        Dialog dialog = this.xINpNt2d;
        if (dialog != null) {
            dialog.cancel();
            this.xINpNt2d = null;
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.njNibPNp = true;
        this.gmzPK = new ArrayList();
        this.vo5p9AUA = new ArrayList();
        this.zYD7SXW6 = new long[0];
        n6gcj6.MY3jR.eLbhX59K(getContext()).aXYSYCVY().eLbhX59K();
        this.njNibPNp = false;
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        int iWPmIc = wPmIc(this.vo5p9AUA, this.zYD7SXW6, 0);
        int iWPmIc2 = wPmIc(this.gmzPK, this.zYD7SXW6, -1);
        Bv3FS bv3FS = new Bv3FS(getActivity(), this.vo5p9AUA, iWPmIc);
        Bv3FS bv3FS2 = new Bv3FS(getActivity(), this.gmzPK, iWPmIc2);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        View viewInflate = getActivity().getLayoutInflater().inflate(n6gcj6.JQAVH.cast_tracks_chooser_dialog_layout, (ViewGroup) null);
        int i10 = n6gcj6.GU39Hcg.text_list_view;
        ListView listView = (ListView) viewInflate.findViewById(i10);
        int i11 = n6gcj6.GU39Hcg.audio_list_view;
        ListView listView2 = (ListView) viewInflate.findViewById(i11);
        TabHost tabHost = (TabHost) viewInflate.findViewById(n6gcj6.GU39Hcg.tab_host);
        tabHost.setup();
        if (bv3FS.getCount() == 0) {
            listView.setVisibility(4);
        } else {
            listView.setAdapter((ListAdapter) bv3FS);
            TabHost.TabSpec tabSpecNewTabSpec = tabHost.newTabSpec("textTab");
            tabSpecNewTabSpec.setContent(i10);
            tabSpecNewTabSpec.setIndicator(getActivity().getString(n6gcj6.Lx1jI.cast_tracks_chooser_dialog_subtitles));
            tabHost.addTab(tabSpecNewTabSpec);
        }
        if (bv3FS2.getCount() <= 1) {
            listView2.setVisibility(4);
        } else {
            listView2.setAdapter((ListAdapter) bv3FS2);
            TabHost.TabSpec tabSpecNewTabSpec2 = tabHost.newTabSpec("audioTab");
            tabSpecNewTabSpec2.setContent(i11);
            tabSpecNewTabSpec2.setIndicator(getActivity().getString(n6gcj6.Lx1jI.cast_tracks_chooser_dialog_audio));
            tabHost.addTab(tabSpecNewTabSpec2);
        }
        builder.setView(viewInflate).setPositiveButton(getActivity().getString(n6gcj6.Lx1jI.cast_tracks_chooser_dialog_ok), new HicDZW(this, bv3FS, bv3FS2)).setNegativeButton(n6gcj6.Lx1jI.cast_tracks_chooser_dialog_cancel, new GU39Hcg(this));
        Dialog dialog = this.xINpNt2d;
        if (dialog != null) {
            dialog.cancel();
            this.xINpNt2d = null;
        }
        AlertDialog alertDialogCreate = builder.create();
        this.xINpNt2d = alertDialogCreate;
        return alertDialogCreate;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }
}
