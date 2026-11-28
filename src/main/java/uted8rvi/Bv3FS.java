package uted8rvi;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.TextView;
import com.google.android.gms.cast.MediaTrack;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS extends ArrayAdapter implements View.OnClickListener {
    public final Context njNibPNp;
    public int vo5p9AUA;

    public Bv3FS(Context context, List list, int i10) {
        super(context, n6gcj6.JQAVH.cast_tracks_chooser_dialog_row_layout, list == null ? new ArrayList() : list);
        this.njNibPNp = context;
        this.vo5p9AUA = i10;
    }

    public final MediaTrack eszJ2B0a() {
        int i10 = this.vo5p9AUA;
        if (i10 < 0 || i10 >= getCount()) {
            return null;
        }
        return (MediaTrack) getItem(this.vo5p9AUA);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008d  */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        Lx1jI lx1jI;
        if (view == null) {
            view = ((LayoutInflater) f5zilcb.VVpVRy.uTIfLNK0((LayoutInflater) this.njNibPNp.getSystemService("layout_inflater"))).inflate(n6gcj6.JQAVH.cast_tracks_chooser_dialog_row_layout, viewGroup, false);
            lx1jI = new Lx1jI(this, (TextView) view.findViewById(n6gcj6.GU39Hcg.text), (RadioButton) view.findViewById(n6gcj6.GU39Hcg.radio), null);
            view.setTag(lx1jI);
        } else {
            lx1jI = (Lx1jI) f5zilcb.VVpVRy.uTIfLNK0((Lx1jI) view.getTag());
        }
        lx1jI.aXYSYCVY.setTag(Integer.valueOf(i10));
        lx1jI.aXYSYCVY.setChecked(this.vo5p9AUA == i10);
        view.setOnClickListener(this);
        MediaTrack mediaTrack = (MediaTrack) f5zilcb.VVpVRy.uTIfLNK0((MediaTrack) getItem(i10));
        String strZlPyDfl = mediaTrack.zlPyDfl();
        Locale localeFIz14cTt = mediaTrack.fIz14cTt();
        if (TextUtils.isEmpty(strZlPyDfl)) {
            if (mediaTrack.vY04b() == 2) {
                strZlPyDfl = this.njNibPNp.getString(n6gcj6.Lx1jI.cast_tracks_chooser_dialog_closed_captions);
            } else if (localeFIz14cTt != null) {
                strZlPyDfl = localeFIz14cTt.getDisplayLanguage();
                if (TextUtils.isEmpty(strZlPyDfl)) {
                    strZlPyDfl = this.njNibPNp.getString(n6gcj6.Lx1jI.cast_tracks_chooser_dialog_default_track_name, Integer.valueOf(i10 + 1));
                }
            } else {
                strZlPyDfl = this.njNibPNp.getString(n6gcj6.Lx1jI.cast_tracks_chooser_dialog_default_track_name, Integer.valueOf(i10 + 1));
            }
        }
        lx1jI.eszJ2B0a.setText(strZlPyDfl);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.vo5p9AUA = ((Integer) f5zilcb.VVpVRy.uTIfLNK0(((Lx1jI) f5zilcb.VVpVRy.uTIfLNK0((Lx1jI) view.getTag())).aXYSYCVY.getTag())).intValue();
        notifyDataSetChanged();
    }
}
