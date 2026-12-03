.class public final LM1/o;
.super Ly1/b;
.source "SourceFile"


# instance fields
.field public m:LK0/j;

.field public synthetic n:Ljava/lang/Object;

.field public o:I


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LM1/o;->n:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LM1/o;->o:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LM1/o;->o:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-static {p1, p1, p0}, LM1/j;->a(LM1/r;LK0/j;Ly1/b;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
