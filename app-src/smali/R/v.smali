.class public final LR/v;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LA/c;

.field public final b:LR/r;

.field public final c:LR/q;

.field public final d:Ln0/d;

.field public final e:Ln0/d;

.field public final f:Le/f;

.field public g:Lo/Y;

.field public h:Lo/Y;

.field public i:J

.field public j:J


# direct methods
.method public constructor <init>(LA/c;LR/r;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR/v;->a:LA/c;

    .line 5
    .line 6
    iput-object p2, p0, LR/v;->b:LR/r;

    .line 7
    .line 8
    new-instance p1, LR/q;

    .line 9
    .line 10
    invoke-direct {p1}, LR/q;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LR/v;->c:LR/q;

    .line 14
    .line 15
    new-instance p1, Ln0/d;

    .line 16
    .line 17
    invoke-direct {p1}, Ln0/d;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LR/v;->d:Ln0/d;

    .line 21
    .line 22
    new-instance p1, Ln0/d;

    .line 23
    .line 24
    invoke-direct {p1}, Ln0/d;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, LR/v;->e:Ln0/d;

    .line 28
    .line 29
    new-instance p1, Le/f;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    const/16 p2, 0x10

    .line 35
    .line 36
    invoke-static {p2}, Ljava/lang/Integer;->bitCount(I)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v1, 0x1

    .line 41
    if-eq v0, v1, :cond_0

    .line 42
    .line 43
    const/16 p2, 0xf

    .line 44
    .line 45
    invoke-static {p2}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    shl-int/2addr p2, v1

    .line 50
    :cond_0
    const/4 v0, 0x0

    .line 51
    iput v0, p1, Le/f;->a:I

    .line 52
    .line 53
    iput v0, p1, Le/f;->b:I

    .line 54
    .line 55
    new-array v0, p2, [J

    .line 56
    .line 57
    iput-object v0, p1, Le/f;->d:Ljava/lang/Object;

    .line 58
    .line 59
    sub-int/2addr p2, v1

    .line 60
    iput p2, p1, Le/f;->c:I

    .line 61
    .line 62
    iput-object p1, p0, LR/v;->f:Le/f;

    .line 63
    .line 64
    sget-object p1, Lo/Y;->d:Lo/Y;

    .line 65
    .line 66
    iput-object p1, p0, LR/v;->h:Lo/Y;

    .line 67
    .line 68
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    iput-wide p1, p0, LR/v;->j:J

    .line 74
    .line 75
    return-void
.end method
