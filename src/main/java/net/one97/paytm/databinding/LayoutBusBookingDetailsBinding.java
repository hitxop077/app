package net.one97.paytm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.paytm.utility.RoboTextView;
import net.one97.paytm.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LayoutBusBookingDetailsBinding extends VI3TfJlk {
    public final View bottomView;
    public final ConstraintLayout lytStationDetails;
    public final LayoutTimerViewBinding lytTimerView;
    public final View separator;
    public final RoboTextView tvArrivalTime;
    public final RoboTextView tvDeptTime;
    public final RoboTextView tvDestStation;
    public final RoboTextView tvPassengerDetails;
    public final RoboTextView tvSourceStation;
    public final RoboTextView tvTitle;
    public final RoboTextView tvViewDetails;

    public LayoutBusBookingDetailsBinding(Object obj, View view, int i10, View view2, ConstraintLayout constraintLayout, LayoutTimerViewBinding layoutTimerViewBinding, View view3, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, RoboTextView roboTextView4, RoboTextView roboTextView5, RoboTextView roboTextView6, RoboTextView roboTextView7) {
        super(obj, view, i10);
        this.bottomView = view2;
        this.lytStationDetails = constraintLayout;
        this.lytTimerView = layoutTimerViewBinding;
        this.separator = view3;
        this.tvArrivalTime = roboTextView;
        this.tvDeptTime = roboTextView2;
        this.tvDestStation = roboTextView3;
        this.tvPassengerDetails = roboTextView4;
        this.tvSourceStation = roboTextView5;
        this.tvTitle = roboTextView6;
        this.tvViewDetails = roboTextView7;
    }

    public static LayoutBusBookingDetailsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutBusBookingDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutBusBookingDetailsBinding bind(View view, Object obj) {
        return (LayoutBusBookingDetailsBinding) VI3TfJlk.bind(obj, view, R.layout.layout_bus_booking_details);
    }

    @Deprecated
    public static LayoutBusBookingDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutBusBookingDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_bus_booking_details, viewGroup, z10, obj);
    }

    public static LayoutBusBookingDetailsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutBusBookingDetailsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutBusBookingDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_bus_booking_details, null, false, obj);
    }
}
