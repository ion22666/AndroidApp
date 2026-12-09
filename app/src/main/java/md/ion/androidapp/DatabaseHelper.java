package md.ion.androidapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "loans.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE loans (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "borrower TEXT NOT NULL," +
                "amount REAL NOT NULL," +
                "interest_rate REAL NOT NULL," +
                "months INTEGER NOT NULL," +
                "start_date TEXT NOT NULL," +
                "loan_type TEXT NOT NULL," +
                "status TEXT NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS loans");
        onCreate(db);
    }

    public long insertLoan(Loan loan) {
        return getWritableDatabase().insert("loans", null, values(loan));
    }

    public int updateLoan(Loan loan) {
        return getWritableDatabase().update("loans", values(loan), "id=?",
                new String[]{String.valueOf(loan.id)});
    }

    public int deleteLoan(long id) {
        return getWritableDatabase().delete("loans", "id=?",
                new String[]{String.valueOf(id)});
    }

    private ContentValues values(Loan loan) {
        ContentValues v = new ContentValues();
        v.put("borrower", loan.borrower);
        v.put("amount", loan.amount);
        v.put("interest_rate", loan.interestRate);
        v.put("months", loan.months);
        v.put("start_date", loan.startDate);
        v.put("loan_type", loan.type);
        v.put("status", loan.status);
        return v;
    }

    public Loan getLoan(long id) {
        Cursor c = getReadableDatabase().query("loans", null, "id=?",
                new String[]{String.valueOf(id)}, null, null, null);
        try {
            return c.moveToFirst() ? readLoan(c) : null;
        } finally {
            c.close();
        }
    }

    public ArrayList<Loan> getLoans() {
        ArrayList<Loan> loans = new ArrayList<>();
        Cursor c = getReadableDatabase().query("loans", null, null, null,
                null, null, "id DESC");
        try {
            while (c.moveToNext()) loans.add(readLoan(c));
        } finally {
            c.close();
        }
        return loans;
    }

    private Loan readLoan(Cursor c) {
        return new Loan(c.getLong(c.getColumnIndexOrThrow("id")),
                c.getString(c.getColumnIndexOrThrow("borrower")),
                c.getDouble(c.getColumnIndexOrThrow("amount")),
                c.getDouble(c.getColumnIndexOrThrow("interest_rate")),
                c.getInt(c.getColumnIndexOrThrow("months")),
                c.getString(c.getColumnIndexOrThrow("start_date")),
                c.getString(c.getColumnIndexOrThrow("loan_type")),
                c.getString(c.getColumnIndexOrThrow("status")));
    }
}
