.class public final LN1/f;
.super Ly1/b;
.source "SourceFile"


# instance fields
.field public m:LN1/g;

.field public n:LN1/d;

.field public o:LN1/i;

.field public p:LK1/K;

.field public q:Ljava/lang/Object;

.field public synthetic r:Ljava/lang/Object;

.field public final synthetic s:LN1/g;

.field public t:I


# direct methods
.method public constructor <init>(LN1/g;Ly1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN1/f;->s:LN1/g;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Ly1/b;-><init>(Lw1/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LN1/f;->r:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LN1/f;->t:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LN1/f;->t:I

    .line 9
    .line 10
    iget-object p1, p0, LN1/f;->s:LN1/g;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, LN1/g;->a(LN1/d;Lw1/d;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
