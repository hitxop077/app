package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.paytm.utility.RoboTextView;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ViewFlightJourneyDetailsBinding extends VI3TfJlk {
    public final ImageView ivFlightIcon;
    public final RoboTextView tvDestStationName;
    public final RoboTextView tvDestStationTime;
    public final RoboTextView tvSourceStationName;
    public final RoboTextView tvSourceStationTime;
    public final RoboTextView tvStop;
    public final View view1;
    public final View view2;
    public final View viewNonStop;
    public final ConstraintLayout viewWithStop;

    public ViewFlightJourneyDetailsBinding(Object obj, View view, int i10, ImageView imageView, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, RoboTextView roboTextView4, RoboTextView roboTextView5, View view2, View view3, View view4, ConstraintLayout constraintLayout) {
        super(obj, view, i10);
        this.ivFlightIcon = imageView;
        this.tvDestStationName = roboTextView;
        this.tvDestStationTime = roboTextView2;
        this.tvSourceStationName = roboTextView3;
        this.tvSourceStationTime = roboTextView4;
        this.tvStop = roboTextView5;
        this.view1 = view2;
        this.view2 = view3;
        this.viewNonStop = view4;
        this.viewWithStop = constraintLayout;
    }

    public static ViewFlightJourneyDetailsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ViewFlightJourneyDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ViewFlightJourneyDetailsBinding bind(View view, Object obj) {
        return (ViewFlightJourneyDetailsBinding) VI3TfJlk.bind(obj, view, R.layout.view_flight_journey_details);
    }

    @Deprecated
    public static ViewFlightJourneyDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ViewFlightJourneyDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.view_flight_journey_details, viewGroup, z10, obj);
    }

    public static ViewFlightJourneyDetailsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ViewFlightJourneyDetailsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ViewFlightJourneyDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.view_flight_journey_details, null, false, obj);
    }
}
