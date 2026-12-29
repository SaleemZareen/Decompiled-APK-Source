package a.r;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* JADX INFO: compiled from: MultiDexExtractor.java */
/* JADX INFO: loaded from: classes.dex */
final class b implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final File f628f;
    private final long g;
    private final File h;
    private final RandomAccessFile i;
    private final FileChannel j;
    private final FileLock k;

    /* JADX INFO: compiled from: MultiDexExtractor.java */
    class a implements FileFilter {
        a(b bVar) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return !file.getName().equals("MultiDex.lock");
        }
    }

    /* JADX INFO: renamed from: a.r.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MultiDexExtractor.java */
    private static class C0033b extends File {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f629f;

        public C0033b(File file, String str) {
            super(file, str);
            this.f629f = -1L;
        }
    }

    b(File file, File file2) throws IOException {
        Log.i("MultiDex", "MultiDexExtractor(" + file.getPath() + ", " + file2.getPath() + ")");
        this.f628f = file;
        this.h = file2;
        this.g = h(file);
        File file3 = new File(file2, "MultiDex.lock");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
        this.i = randomAccessFile;
        try {
            FileChannel channel = randomAccessFile.getChannel();
            this.j = channel;
            try {
                Log.i("MultiDex", "Blocking on lock " + file3.getPath());
                this.k = channel.lock();
                Log.i("MultiDex", file3.getPath() + " locked");
            } catch (IOException e2) {
                e = e2;
                b(this.j);
                throw e;
            } catch (Error e3) {
                e = e3;
                b(this.j);
                throw e;
            } catch (RuntimeException e4) {
                e = e4;
                b(this.j);
                throw e;
            }
        } catch (IOException | Error | RuntimeException e5) {
            b(this.i);
            throw e5;
        }
    }

    private void a() {
        File[] fileArrListFiles = this.h.listFiles(new a(this));
        if (fileArrListFiles == null) {
            Log.w("MultiDex", "Failed to list secondary dex dir content (" + this.h.getPath() + ").");
            return;
        }
        for (File file : fileArrListFiles) {
            Log.i("MultiDex", "Trying to delete old file " + file.getPath() + " of size " + file.length());
            if (file.delete()) {
                Log.i("MultiDex", "Deleted old file " + file.getPath());
            } else {
                Log.w("MultiDex", "Failed to delete old file " + file.getPath());
            }
        }
    }

    private static void b(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e2) {
            Log.w("MultiDex", "Failed to close resource", e2);
        }
    }

    private static void d(ZipFile zipFile, ZipEntry zipEntry, File file, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File fileCreateTempFile = File.createTempFile("tmp-" + str, ".zip", file.getParentFile());
        Log.i("MultiDex", "Extracting " + fileCreateTempFile.getPath());
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(fileCreateTempFile)));
            try {
                ZipEntry zipEntry2 = new ZipEntry("classes.dex");
                zipEntry2.setTime(zipEntry.getTime());
                zipOutputStream.putNextEntry(zipEntry2);
                byte[] bArr = new byte[16384];
                for (int i = inputStream.read(bArr); i != -1; i = inputStream.read(bArr)) {
                    zipOutputStream.write(bArr, 0, i);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                if (!fileCreateTempFile.setReadOnly()) {
                    throw new IOException("Failed to mark readonly \"" + fileCreateTempFile.getAbsolutePath() + "\" (tmp of \"" + file.getAbsolutePath() + "\")");
                }
                Log.i("MultiDex", "Renaming to " + file.getPath());
                if (fileCreateTempFile.renameTo(file)) {
                    b(inputStream);
                    fileCreateTempFile.delete();
                    return;
                }
                throw new IOException("Failed to rename \"" + fileCreateTempFile.getAbsolutePath() + "\" to \"" + file.getAbsolutePath() + "\"");
            } catch (Throwable th) {
                zipOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            b(inputStream);
            fileCreateTempFile.delete();
            throw th2;
        }
    }

    private static SharedPreferences f(Context context) {
        return context.getSharedPreferences("multidex.version", Build.VERSION.SDK_INT < 11 ? 0 : 4);
    }

    private static long g(File file) {
        long jLastModified = file.lastModified();
        return jLastModified == -1 ? jLastModified - 1 : jLastModified;
    }

    private static long h(File file) throws IOException {
        long jC = c.c(file);
        return jC == -1 ? jC - 1 : jC;
    }

    private static boolean i(Context context, File file, long j, String str) {
        SharedPreferences sharedPreferencesF = f(context);
        if (sharedPreferencesF.getLong(str + "timestamp", -1L) == g(file)) {
            if (sharedPreferencesF.getLong(str + "crc", -1L) == j) {
                return false;
            }
        }
        return true;
    }

    private List<C0033b> k(Context context, String str) throws IOException {
        Log.i("MultiDex", "loading existing secondary dex files");
        String str2 = this.f628f.getName() + ".classes";
        SharedPreferences sharedPreferencesF = f(context);
        int i = sharedPreferencesF.getInt(str + "dex.number", 1);
        ArrayList arrayList = new ArrayList(i + (-1));
        int i2 = 2;
        while (i2 <= i) {
            C0033b c0033b = new C0033b(this.h, str2 + i2 + ".zip");
            if (!c0033b.isFile()) {
                throw new IOException("Missing extracted secondary dex file '" + c0033b.getPath() + "'");
            }
            c0033b.f629f = h(c0033b);
            long j = sharedPreferencesF.getLong(str + "dex.crc." + i2, -1L);
            long j2 = sharedPreferencesF.getLong(str + "dex.time." + i2, -1L);
            long jLastModified = c0033b.lastModified();
            if (j2 == jLastModified) {
                String str3 = str2;
                SharedPreferences sharedPreferences = sharedPreferencesF;
                if (j == c0033b.f629f) {
                    arrayList.add(c0033b);
                    i2++;
                    sharedPreferencesF = sharedPreferences;
                    str2 = str3;
                }
            }
            throw new IOException("Invalid extracted dex: " + c0033b + " (key \"" + str + "\"), expected modification time: " + j2 + ", modification time: " + jLastModified + ", expected crc: " + j + ", file crc: " + c0033b.f629f);
        }
        return arrayList;
    }

    private List<C0033b> m() throws IOException {
        boolean z;
        String str = this.f628f.getName() + ".classes";
        a();
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(this.f628f);
        try {
            ZipEntry entry = zipFile.getEntry("classes2.dex");
            int i = 2;
            while (entry != null) {
                C0033b c0033b = new C0033b(this.h, str + i + ".zip");
                arrayList.add(c0033b);
                Log.i("MultiDex", "Extraction is needed for file " + c0033b);
                int i2 = 0;
                boolean z2 = false;
                while (i2 < 3 && !z2) {
                    int i3 = i2 + 1;
                    d(zipFile, entry, c0033b, str);
                    try {
                        c0033b.f629f = h(c0033b);
                        z = true;
                    } catch (IOException e2) {
                        Log.w("MultiDex", "Failed to read crc from " + c0033b.getAbsolutePath(), e2);
                        z = false;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Extraction ");
                    sb.append(z ? "succeeded" : "failed");
                    sb.append(" '");
                    sb.append(c0033b.getAbsolutePath());
                    sb.append("': length ");
                    sb.append(c0033b.length());
                    sb.append(" - crc: ");
                    sb.append(c0033b.f629f);
                    Log.i("MultiDex", sb.toString());
                    if (!z) {
                        c0033b.delete();
                        if (c0033b.exists()) {
                            Log.w("MultiDex", "Failed to delete corrupted secondary dex '" + c0033b.getPath() + "'");
                        }
                    }
                    z2 = z;
                    i2 = i3;
                }
                if (!z2) {
                    throw new IOException("Could not create zip file " + c0033b.getAbsolutePath() + " for secondary dex (" + i + ")");
                }
                i++;
                entry = zipFile.getEntry("classes" + i + ".dex");
            }
            try {
                zipFile.close();
            } catch (IOException e3) {
                Log.w("MultiDex", "Failed to close resource", e3);
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                zipFile.close();
                throw th;
            } catch (IOException e4) {
                Log.w("MultiDex", "Failed to close resource", e4);
                throw th;
            }
        }
    }

    private static void n(Context context, String str, long j, long j2, List<C0033b> list) {
        SharedPreferences.Editor editorEdit = f(context).edit();
        editorEdit.putLong(str + "timestamp", j);
        editorEdit.putLong(str + "crc", j2);
        editorEdit.putInt(str + "dex.number", list.size() + 1);
        int i = 2;
        for (C0033b c0033b : list) {
            editorEdit.putLong(str + "dex.crc." + i, c0033b.f629f);
            editorEdit.putLong(str + "dex.time." + i, c0033b.lastModified());
            i++;
        }
        editorEdit.commit();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.k.release();
        this.j.close();
        this.i.close();
    }

    List<? extends File> j(Context context, String str, boolean z) throws IOException {
        List<C0033b> listM;
        List<C0033b> listK;
        Log.i("MultiDex", "MultiDexExtractor.load(" + this.f628f.getPath() + ", " + z + ", " + str + ")");
        if (!this.k.isValid()) {
            throw new IllegalStateException("MultiDexExtractor was closed");
        }
        if (!z && !i(context, this.f628f, this.g, str)) {
            try {
                listK = k(context, str);
            } catch (IOException e2) {
                Log.w("MultiDex", "Failed to reload existing extracted secondary dex files, falling back to fresh extraction", e2);
                listM = m();
                n(context, str, g(this.f628f), this.g, listM);
                listK = listM;
            }
            Log.i("MultiDex", "load found " + listK.size() + " secondary dex files");
            return listK;
        }
        if (z) {
            Log.i("MultiDex", "Forced extraction must be performed.");
        } else {
            Log.i("MultiDex", "Detected that extraction must be performed.");
        }
        listM = m();
        n(context, str, g(this.f628f), this.g, listM);
        listK = listM;
        Log.i("MultiDex", "load found " + listK.size() + " secondary dex files");
        return listK;
    }
}
