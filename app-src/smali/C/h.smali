.class public abstract LC/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# instance fields
.field public final j:Ljava/lang/String;

.field public final k:LC/g;

.field public final l:J

.field public final m:I

.field public final n:J

.field public final o:Lo/k;

.field public final p:Ljava/lang/String;

.field public final q:Ljava/lang/String;

.field public final r:J

.field public final s:J

.field public final t:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LC/g;JIJLo/k;Ljava/lang/String;Ljava/lang/String;JJZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC/h;->j:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LC/h;->k:LC/g;

    .line 7
    .line 8
    iput-wide p3, p0, LC/h;->l:J

    .line 9
    .line 10
    iput p5, p0, LC/h;->m:I

    .line 11
    .line 12
    iput-wide p6, p0, LC/h;->n:J

    .line 13
    .line 14
    iput-object p8, p0, LC/h;->o:Lo/k;

    .line 15
    .line 16
    iput-object p9, p0, LC/h;->p:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p10, p0, LC/h;->q:Ljava/lang/String;

    .line 19
    .line 20
    iput-wide p11, p0, LC/h;->r:J

    .line 21
    .line 22
    iput-wide p13, p0, LC/h;->s:J

    .line 23
    .line 24
    iput-boolean p15, p0, LC/h;->t:Z

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, LC/h;->n:J

    .line 8
    .line 9
    cmp-long v0, v2, v0

    .line 10
    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    cmp-long p1, v2, v0

    .line 20
    .line 21
    if-gez p1, :cond_1

    .line 22
    .line 23
    const/4 p1, -0x1

    .line 24
    return p1

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return p1
.end method
