.class public final LI/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI/i;


# instance fields
.field public final a:LH/n;

.field public b:LT/I;

.field public c:J

.field public d:J

.field public e:I


# direct methods
.method public constructor <init>(LH/n;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/j;->a:LH/n;

    .line 5
    .line 6
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    iput-wide v0, p0, LI/j;->c:J

    .line 12
    .line 13
    const-wide/16 v0, 0x0

    .line 14
    .line 15
    iput-wide v0, p0, LI/j;->d:J

    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    iput p1, p0, LI/j;->e:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 0

    .line 1
    iput-wide p1, p0, LI/j;->c:J

    .line 2
    .line 3
    iput-wide p3, p0, LI/j;->d:J

    .line 4
    .line 5
    return-void
.end method

.method public final b(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LI/j;->c:J

    .line 2
    .line 3
    return-void
.end method

.method public final c(Lr/o;JIZ)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p4

    .line 4
    .line 5
    iget-object v2, v0, LI/j;->b:LT/I;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget v2, v0, LI/j;->e:I

    .line 11
    .line 12
    const/4 v3, -0x1

    .line 13
    if-eq v2, v3, :cond_0

    .line 14
    .line 15
    invoke-static {v2}, LH/j;->a(I)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eq v1, v2, :cond_0

    .line 20
    .line 21
    sget v3, Lr/w;->a:I

    .line 22
    .line 23
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 24
    .line 25
    new-instance v3, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v4, "Received RTP packet with unexpected sequence number. Expected: "

    .line 28
    .line 29
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, "; received: "

    .line 36
    .line 37
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v2, "."

    .line 44
    .line 45
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const-string v3, "RtpPcmReader"

    .line 53
    .line 54
    invoke-static {v3, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    :cond_0
    iget-wide v4, v0, LI/j;->d:J

    .line 58
    .line 59
    iget-wide v8, v0, LI/j;->c:J

    .line 60
    .line 61
    iget-object v2, v0, LI/j;->a:LH/n;

    .line 62
    .line 63
    iget v10, v2, LH/n;->b:I

    .line 64
    .line 65
    move-wide/from16 v6, p2

    .line 66
    .line 67
    invoke-static/range {v4 .. v10}, La/a;->T(JJJI)J

    .line 68
    .line 69
    .line 70
    move-result-wide v12

    .line 71
    invoke-virtual/range {p1 .. p1}, Lr/o;->a()I

    .line 72
    .line 73
    .line 74
    move-result v15

    .line 75
    iget-object v2, v0, LI/j;->b:LT/I;

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    move-object/from16 v4, p1

    .line 79
    .line 80
    invoke-interface {v2, v4, v15, v3}, LT/I;->c(Lr/o;II)V

    .line 81
    .line 82
    .line 83
    iget-object v11, v0, LI/j;->b:LT/I;

    .line 84
    .line 85
    const/16 v16, 0x0

    .line 86
    .line 87
    const/16 v17, 0x0

    .line 88
    .line 89
    const/4 v14, 0x1

    .line 90
    invoke-interface/range {v11 .. v17}, LT/I;->d(JIIILT/H;)V

    .line 91
    .line 92
    .line 93
    iput v1, v0, LI/j;->e:I

    .line 94
    .line 95
    return-void
.end method

.method public final d(LT/q;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-interface {p1, p2, v0}, LT/q;->E(II)LT/I;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    iput-object p1, p0, LI/j;->b:LT/I;

    .line 7
    .line 8
    iget-object p2, p0, LI/j;->a:LH/n;

    .line 9
    .line 10
    iget-object p2, p2, LH/n;->c:Lo/n;

    .line 11
    .line 12
    invoke-interface {p1, p2}, LT/I;->a(Lo/n;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
