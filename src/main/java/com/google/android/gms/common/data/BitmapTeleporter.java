package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import f5zilcb.VVpVRy;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import mkegl00m.N1vNRFSd;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = new N1vNRFSd();
    public File fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public ParcelFileDescriptor vo5p9AUA;
    public Bitmap zYD7SXW6 = null;
    public boolean xINpNt2d = false;

    public BitmapTeleporter(int i10, ParcelFileDescriptor parcelFileDescriptor, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = parcelFileDescriptor;
        this.gmzPK = i11;
    }

    public static final void q1ORKN(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public Bitmap qLLw0g() {
        if (!this.xINpNt2d) {
            DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream((ParcelFileDescriptor) VVpVRy.uTIfLNK0(this.vo5p9AUA)));
            try {
                try {
                    byte[] bArr = new byte[dataInputStream.readInt()];
                    int i10 = dataInputStream.readInt();
                    int i11 = dataInputStream.readInt();
                    Bitmap.Config configValueOf = Bitmap.Config.valueOf(dataInputStream.readUTF());
                    dataInputStream.read(bArr);
                    q1ORKN(dataInputStream);
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, configValueOf);
                    bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
                    this.zYD7SXW6 = bitmapCreateBitmap;
                    this.xINpNt2d = true;
                } catch (IOException e10) {
                    throw new IllegalStateException("Could not read from parcel file descriptor", e10);
                }
            } catch (Throwable th2) {
                q1ORKN(dataInputStream);
                throw th2;
            }
        }
        return this.zYD7SXW6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (this.vo5p9AUA == null) {
            Bitmap bitmap = (Bitmap) VVpVRy.uTIfLNK0(this.zYD7SXW6);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byte[] bArrArray = byteBufferAllocate.array();
            File file = this.fdmP9GD;
            if (file == null) {
                throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
            }
            try {
                File fileCreateTempFile = File.createTempFile("teleporter", ".tmp", file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    this.vo5p9AUA = ParcelFileDescriptor.open(fileCreateTempFile, 268435456);
                    fileCreateTempFile.delete();
                    DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStream));
                    try {
                        try {
                            dataOutputStream.writeInt(bArrArray.length);
                            dataOutputStream.writeInt(bitmap.getWidth());
                            dataOutputStream.writeInt(bitmap.getHeight());
                            dataOutputStream.writeUTF(bitmap.getConfig().toString());
                            dataOutputStream.write(bArrArray);
                            q1ORKN(dataOutputStream);
                        } catch (IOException e10) {
                            throw new IllegalStateException("Could not write into unlinked file", e10);
                        }
                    } catch (Throwable th2) {
                        q1ORKN(dataOutputStream);
                        throw th2;
                    }
                } catch (FileNotFoundException unused) {
                    throw new IllegalStateException("Temporary file is somehow already deleted");
                }
            } catch (IOException e11) {
                throw new IllegalStateException("Could not create temporary file", e11);
            }
        }
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.yxejkub(parcel, 1, this.njNibPNp);
        AAnYcst.c1pvtY(parcel, 2, this.vo5p9AUA, i10 | 1, false);
        AAnYcst.yxejkub(parcel, 3, this.gmzPK);
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
        this.vo5p9AUA = null;
    }
}
