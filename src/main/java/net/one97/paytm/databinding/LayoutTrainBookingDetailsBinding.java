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
public abstract class LayoutTrainBookingDetailsBinding extends VI3TfJlk {
    public final ConstraintLayout lytStationDetails;
    public final LayoutTimerViewBinding lytTimerView;
    public final RoboTextView tvArrivalTime;
    public final RoboTextView tvDeptTime;
    public final RoboTextView tvDestStation;
    public final RoboTextView tvInfoText;
    public final RoboTextView tvPassengerDetails;
    public final RoboTextView tvSourceStation;
    public final RoboTextView tvTitle;
    public final RoboTextView tvTrainStatus;
    public final RoboTextView tvViewDetails;
    public final View view1;

    public LayoutTrainBookingDetailsBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, LayoutTimerViewBinding layoutTimerViewBinding, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, RoboTextView roboTextView4, RoboTextView roboTextView5, RoboTextView roboTextView6, RoboTextView roboTextView7, RoboTextView roboTextView8, RoboTextView roboTextView9, View view2) {
        super(obj, view, i10);
        this.lytStationDetails = constraintLayout;
        this.lytTimerView = layoutTimerViewBinding;
        this.tvArrivalTime = roboTextView;
        this.tvDeptTime = roboTextView2;
        this.tvDestStation = roboTextView3;
        this.tvInfoText = roboTextView4;
        this.tvPassengerDetails = roboTextView5;
        this.tvSourceStation = roboTextView6;
        this.tvTitle = roboTextView7;
        this.tvTrainStatus = roboTextView8;
        this.tvViewDetails = roboTextView9;
        this.view1 = view2;
    }

    public static LayoutTrainBookingDetailsBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutTrainBookingDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutTrainBookingDetailsBinding bind(View view, Object obj) {
        return (LayoutTrainBookingDetailsBinding) VI3TfJlk.bind(obj, view, R.layout.layout_train_booking_details);
    }

    @Deprecated
    public static LayoutTrainBookingDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutTrainBookingDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_train_booking_details, viewGroup, z10, obj);
    }

    public static LayoutTrainBookingDetailsBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutTrainBookingDetailsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutTrainBookingDetailsBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_train_booking_details, null, false, obj);
    }
}
