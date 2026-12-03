.class public final LN1/e;
.super Ly1/b;
.source "SourceFile"


# instance fields
.field public m:LN1/d;

.field public n:LM1/s;

.field public o:LM1/a;

.field public p:Z

.field public synthetic q:Ljava/lang/Object;

.field public r:I


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LN1/e;->q:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LN1/e;->r:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LN1/e;->r:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p1, p1, v0, p0}, LN1/h;->a(LN1/d;LM1/q;ZLy1/b;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
