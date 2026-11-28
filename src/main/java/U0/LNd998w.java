package U0;

import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public static final Pattern eszJ2B0a = Pattern.compile(";");

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(Camera.Size size, Camera.Size size2) {
            int i10 = size.height * size.width;
            int i11 = size2.height * size2.width;
            if (i11 < i10) {
                return -1;
            }
            return i11 > i10 ? 1 : 0;
        }
    }

    public static Point aXYSYCVY(Camera.Parameters parameters, Point point) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                return new Point(previewSize.width, previewSize.height);
            }
            throw new IllegalStateException("Parameters contained no preview size!");
        }
        ArrayList<Camera.Size> arrayList = new ArrayList(supportedPreviewSizes);
        Collections.sort(arrayList, new MY3jR());
        if (Log.isLoggable("CameraConfiguration", 4)) {
            StringBuilder sb2 = new StringBuilder();
            for (Camera.Size size : arrayList) {
                sb2.append(size.width);
                sb2.append('x');
                sb2.append(size.height);
                sb2.append(' ');
            }
        }
        double d10 = ((double) point.x) / ((double) point.y);
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                if (!arrayList.isEmpty()) {
                    Camera.Size size2 = (Camera.Size) arrayList.get(0);
                    Point point2 = new Point(size2.width, size2.height);
                    point2.toString();
                    return point2;
                }
                Camera.Size previewSize2 = parameters.getPreviewSize();
                if (previewSize2 == null) {
                    throw new IllegalStateException("Parameters contained no preview size!");
                }
                Point point3 = new Point(previewSize2.width, previewSize2.height);
                point3.toString();
                return point3;
            }
            Camera.Size size3 = (Camera.Size) it2.next();
            int i10 = size3.width;
            int i11 = size3.height;
            if (i10 * i11 < 153600) {
                it2.remove();
            } else {
                boolean z10 = i10 < i11;
                int i12 = z10 ? i11 : i10;
                int i13 = z10 ? i10 : i11;
                if (Math.abs((((double) i12) / ((double) i13)) - d10) > 0.15d) {
                    it2.remove();
                } else if (i12 == point.x && i13 == point.y) {
                    Point point4 = new Point(i10, i11);
                    point4.toString();
                    return point4;
                }
            }
        }
    }

    public static void dUI84(Camera.Parameters parameters) {
        if (parameters.getMaxNumFocusAreas() > 0) {
            q1ORKN(parameters.getFocusAreas());
            List<Camera.Area> listEszJ2B0a = eszJ2B0a(400);
            q1ORKN(listEszJ2B0a);
            parameters.setFocusAreas(listEszJ2B0a);
        }
    }

    public static String eLbhX59K(String str, Collection collection, String... strArr) {
        Arrays.toString(strArr);
        Objects.toString(collection);
        if (collection == null) {
            return null;
        }
        for (String str2 : strArr) {
            if (collection.contains(str2)) {
                return str2;
            }
        }
        return null;
    }

    public static List eszJ2B0a(int i10) {
        int i11 = -i10;
        return Collections.singletonList(new Camera.Area(new Rect(i11, i11, i10, i10), 1));
    }

    public static void ivfTYNl(Camera.Parameters parameters, boolean z10) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (minExposureCompensation == 0 && maxExposureCompensation == 0) {
            return;
        }
        if (exposureCompensationStep > 0.0f) {
            int iMax = Math.max(Math.min(Math.round((z10 ? 0.0f : 1.5f) / exposureCompensationStep), maxExposureCompensation), minExposureCompensation);
            if (parameters.getExposureCompensation() == iMax) {
                return;
            }
            parameters.setExposureCompensation(iMax);
        }
    }

    public static void oZ7qYn(Camera.Parameters parameters) {
        String strELbhX59K;
        if ("negative".equals(parameters.getColorEffect()) || (strELbhX59K = eLbhX59K("color effect", parameters.getSupportedColorEffects(), "negative")) == null) {
            return;
        }
        parameters.setColorEffect(strELbhX59K);
    }

    public static void osx7Pl0E(Camera.Parameters parameters, boolean z10, boolean z11, boolean z12) {
        String strELbhX59K;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (z10) {
            strELbhX59K = (z12 || z11) ? eLbhX59K("focus mode", supportedFocusModes, "auto") : eLbhX59K("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", "auto");
        } else {
            strELbhX59K = null;
        }
        if (!z12 && strELbhX59K == null) {
            strELbhX59K = eLbhX59K("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (strELbhX59K == null || strELbhX59K.equals(parameters.getFocusMode())) {
            return;
        }
        parameters.setFocusMode(strELbhX59K);
    }

    public static String q1ORKN(Iterable iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            Camera.Area area = (Camera.Area) it2.next();
            sb2.append(area.rect);
            sb2.append(':');
            sb2.append(area.weight);
            sb2.append(' ');
        }
        return sb2.toString();
    }

    public static void qLLw0g(Camera.Parameters parameters) {
        if (!parameters.isVideoStabilizationSupported() || parameters.getVideoStabilization()) {
            return;
        }
        parameters.setVideoStabilization(true);
    }

    public static void rjljd6i(Camera.Parameters parameters) {
        if (parameters.getMaxNumMeteringAreas() > 0) {
            Objects.toString(parameters.getMeteringAreas());
            List<Camera.Area> listEszJ2B0a = eszJ2B0a(400);
            q1ORKN(listEszJ2B0a);
            parameters.setMeteringAreas(listEszJ2B0a);
        }
    }

    public static void zDWsfFRp(Camera.Parameters parameters) {
        String strELbhX59K;
        if ("barcode".equals(parameters.getSceneMode()) || (strELbhX59K = eLbhX59K("scene mode", parameters.getSupportedSceneModes(), "barcode")) == null) {
            return;
        }
        parameters.setSceneMode(strELbhX59K);
    }

    public static void zPJpxWz(Camera.Parameters parameters, boolean z10) {
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        String strELbhX59K = z10 ? eLbhX59K("flash mode", supportedFlashModes, "torch", "on") : eLbhX59K("flash mode", supportedFlashModes, "off");
        if (strELbhX59K == null || strELbhX59K.equals(parameters.getFlashMode())) {
            return;
        }
        parameters.setFlashMode(strELbhX59K);
    }
}
