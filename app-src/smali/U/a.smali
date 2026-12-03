.class public final LU/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT/o;


# static fields
.field public static final q:[I

.field public static final r:[I

.field public static final s:[B

.field public static final t:[B


# instance fields
.field public final a:[B

.field public final b:LT/n;

.field public c:Z

.field public d:J

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:J

.field public j:LT/q;

.field public k:LT/I;

.field public l:LT/I;

.field public m:LT/C;

.field public n:Z

.field public o:J

.field public p:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    new-array v1, v0, [I

    .line 4
    .line 5
    fill-array-data v1, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v1, LU/a;->q:[I

    .line 9
    .line 10
    new-array v0, v0, [I

    .line 11
    .line 12
    fill-array-data v0, :array_1

    .line 13
    .line 14
    .line 15
    sput-object v0, LU/a;->r:[I

    .line 16
    .line 17
    sget v0, Lr/w;->a:I

    .line 18
    .line 19
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 20
    .line 21
    const-string v1, "#!AMR\n"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sput-object v1, LU/a;->s:[B

    .line 28
    .line 29
    const-string v1, "#!AMR-WB\n"

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, LU/a;->t:[B

    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :array_0
    .array-data 4
        0xd
        0xe
        0x10
        0x12
        0x14
        0x15
        0x1b
        0x20
        0x6
        0x7
        0x6
        0x6
        0x1
        0x1
        0x1
        0x1
    .end array-data

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    :array_1
    .array-data 4
        0x12
        0x18
        0x21
        0x25
        0x29
        0x2f
        0x33
        0x3b
        0x3d
        0x6
        0x1
        0x1
        0x1
        0x1
        0x1
        0x1
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v0, v0, [B

    .line 6
    .line 7
    iput-object v0, p0, LU/a;->a:[B

    .line 8
    .line 9
    const/4 v0, -0x1

    .line 10
    iput v0, p0, LU/a;->g:I

    .line 11
    .line 12
    new-instance v0, LT/n;

    .line 13
    .line 14
    invoke-direct {v0}, LT/n;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LU/a;->b:LT/n;

    .line 18
    .line 19
    iput-object v0, p0, LU/a;->l:LT/I;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(JJ)V
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, LU/a;->d:J

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    iput v2, p0, LU/a;->e:I

    .line 7
    .line 8
    iput v2, p0, LU/a;->f:I

    .line 9
    .line 10
    iput-wide p3, p0, LU/a;->o:J

    .line 11
    .line 12
    iget-object p3, p0, LU/a;->m:LT/C;

    .line 13
    .line 14
    instance-of p4, p3, LT/z;

    .line 15
    .line 16
    if-eqz p4, :cond_2

    .line 17
    .line 18
    check-cast p3, LT/z;

    .line 19
    .line 20
    iget-object p4, p3, LT/z;->b:LE/B;

    .line 21
    .line 22
    iget v0, p4, LE/B;->j:I

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object p3, p3, LT/z;->a:LE/B;

    .line 33
    .line 34
    invoke-static {p3, p1, p2}, Lr/w;->b(LE/B;J)I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-virtual {p4, p1}, LE/B;->f(I)J

    .line 39
    .line 40
    .line 41
    move-result-wide p1

    .line 42
    :goto_0
    iput-wide p1, p0, LU/a;->i:J

    .line 43
    .line 44
    iget-wide p3, p0, LU/a;->o:J

    .line 45
    .line 46
    sub-long/2addr p3, p1

    .line 47
    invoke-static {p3, p4}, Ljava/lang/Math;->abs(J)J

    .line 48
    .line 49
    .line 50
    move-result-wide p1

    .line 51
    const-wide/16 p3, 0x4e20

    .line 52
    .line 53
    cmp-long p1, p1, p3

    .line 54
    .line 55
    if-gez p1, :cond_1

    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    const/4 p1, 0x1

    .line 59
    iput-boolean p1, p0, LU/a;->n:Z

    .line 60
    .line 61
    iget-object p1, p0, LU/a;->b:LT/n;

    .line 62
    .line 63
    iput-object p1, p0, LU/a;->l:LT/I;

    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    cmp-long p4, p1, v0

    .line 67
    .line 68
    if-eqz p4, :cond_3

    .line 69
    .line 70
    instance-of p4, p3, Lm0/a;

    .line 71
    .line 72
    if-eqz p4, :cond_3

    .line 73
    .line 74
    check-cast p3, Lm0/a;

    .line 75
    .line 76
    iget-wide v2, p3, Lm0/a;->b:J

    .line 77
    .line 78
    iget p3, p3, Lm0/a;->e:I

    .line 79
    .line 80
    sub-long/2addr p1, v2

    .line 81
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    .line 82
    .line 83
    .line 84
    move-result-wide p1

    .line 85
    const-wide/32 v0, 0x7a1200

    .line 86
    .line 87
    .line 88
    mul-long/2addr p1, v0

    .line 89
    int-to-long p3, p3

    .line 90
    div-long/2addr p1, p3

    .line 91
    iput-wide p1, p0, LU/a;->i:J

    .line 92
    .line 93
    return-void

    .line 94
    :cond_3
    iput-wide v0, p0, LU/a;->i:J

    .line 95
    .line 96
    return-void
.end method

.method public final b(LT/p;)I
    .locals 3

    .line 1
    invoke-interface {p1}, LT/p;->o()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iget-object v1, p0, LU/a;->a:[B

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-interface {p1, v1, v2, v0}, LT/p;->B([BII)V

    .line 9
    .line 10
    .line 11
    aget-byte p1, v1, v2

    .line 12
    .line 13
    and-int/lit16 v0, p1, 0x83

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-gtz v0, :cond_5

    .line 17
    .line 18
    shr-int/lit8 p1, p1, 0x3

    .line 19
    .line 20
    const/16 v0, 0xf

    .line 21
    .line 22
    and-int/2addr p1, v0

    .line 23
    if-ltz p1, :cond_3

    .line 24
    .line 25
    if-gt p1, v0, :cond_3

    .line 26
    .line 27
    iget-boolean v0, p0, LU/a;->c:Z

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    const/16 v2, 0xa

    .line 32
    .line 33
    if-lt p1, v2, :cond_1

    .line 34
    .line 35
    const/16 v2, 0xd

    .line 36
    .line 37
    if-le p1, v2, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    if-nez v0, :cond_3

    .line 41
    .line 42
    const/16 v2, 0xc

    .line 43
    .line 44
    if-lt p1, v2, :cond_1

    .line 45
    .line 46
    const/16 v2, 0xe

    .line 47
    .line 48
    if-le p1, v2, :cond_3

    .line 49
    .line 50
    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    .line 51
    .line 52
    sget-object v0, LU/a;->r:[I

    .line 53
    .line 54
    aget p1, v0, p1

    .line 55
    .line 56
    return p1

    .line 57
    :cond_2
    sget-object v0, LU/a;->q:[I

    .line 58
    .line 59
    aget p1, v0, p1

    .line 60
    .line 61
    return p1

    .line 62
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const-string v2, "Illegal AMR "

    .line 65
    .line 66
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-boolean v2, p0, LU/a;->c:Z

    .line 70
    .line 71
    if-eqz v2, :cond_4

    .line 72
    .line 73
    const-string v2, "WB"

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    const-string v2, "NB"

    .line 77
    .line 78
    :goto_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v2, " frame type "

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {v1, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    throw p1

    .line 98
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v2, "Invalid padding bits for frame header "

    .line 101
    .line 102
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-static {v1, p1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    throw p1
.end method

.method public final c(LT/q;)V
    .locals 2

    .line 1
    iput-object p1, p0, LU/a;->j:LT/q;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-interface {p1, v0, v1}, LT/q;->E(II)LT/I;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LU/a;->k:LT/I;

    .line 10
    .line 11
    iput-object v0, p0, LU/a;->l:LT/I;

    .line 12
    .line 13
    invoke-interface {p1}, LT/q;->k()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final d(LT/p;)Z
    .locals 5

    .line 1
    invoke-interface {p1}, LT/p;->o()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LU/a;->s:[B

    .line 5
    .line 6
    array-length v1, v0

    .line 7
    new-array v1, v1, [B

    .line 8
    .line 9
    array-length v2, v0

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-interface {p1, v1, v3, v2}, LT/p;->B([BII)V

    .line 12
    .line 13
    .line 14
    invoke-static {v1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iput-boolean v3, p0, LU/a;->c:Z

    .line 22
    .line 23
    array-length v0, v0

    .line 24
    invoke-interface {p1, v0}, LT/p;->q(I)V

    .line 25
    .line 26
    .line 27
    return v2

    .line 28
    :cond_0
    invoke-interface {p1}, LT/p;->o()V

    .line 29
    .line 30
    .line 31
    sget-object v0, LU/a;->t:[B

    .line 32
    .line 33
    array-length v1, v0

    .line 34
    new-array v1, v1, [B

    .line 35
    .line 36
    array-length v4, v0

    .line 37
    invoke-interface {p1, v1, v3, v4}, LT/p;->B([BII)V

    .line 38
    .line 39
    .line 40
    invoke-static {v1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    iput-boolean v2, p0, LU/a;->c:Z

    .line 47
    .line 48
    array-length v0, v0

    .line 49
    invoke-interface {p1, v0}, LT/p;->q(I)V

    .line 50
    .line 51
    .line 52
    return v2

    .line 53
    :cond_1
    return v3
.end method

.method public final g(LT/p;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LU/a;->d(LT/p;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final i(LT/p;LT/s;)I
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LU/a;->k:LT/I;

    .line 4
    .line 5
    invoke-static {v1}, Lr/k;->h(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget v1, Lr/w;->a:I

    .line 9
    .line 10
    invoke-interface/range {p1 .. p1}, LT/p;->getPosition()J

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    const-wide/16 v3, 0x0

    .line 15
    .line 16
    cmp-long v1, v1, v3

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    invoke-virtual/range {p0 .. p1}, LU/a;->d(LT/p;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string v1, "Could not find AMR header."

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-static {v2, v1}, Lo/D;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lo/D;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    throw v1

    .line 35
    :cond_1
    :goto_0
    iget-boolean v1, v0, LU/a;->p:Z

    .line 36
    .line 37
    const/4 v2, 0x1

    .line 38
    if-nez v1, :cond_5

    .line 39
    .line 40
    iput-boolean v2, v0, LU/a;->p:Z

    .line 41
    .line 42
    iget-boolean v1, v0, LU/a;->c:Z

    .line 43
    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    const-string v5, "audio/amr-wb"

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const-string v5, "audio/3gpp"

    .line 50
    .line 51
    :goto_1
    if-eqz v1, :cond_3

    .line 52
    .line 53
    const/16 v6, 0x3e80

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    const/16 v6, 0x1f40

    .line 57
    .line 58
    :goto_2
    if-eqz v1, :cond_4

    .line 59
    .line 60
    sget-object v1, LU/a;->r:[I

    .line 61
    .line 62
    const/16 v7, 0x8

    .line 63
    .line 64
    aget v1, v1, v7

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    sget-object v1, LU/a;->q:[I

    .line 68
    .line 69
    const/4 v7, 0x7

    .line 70
    aget v1, v1, v7

    .line 71
    .line 72
    :goto_3
    iget-object v7, v0, LU/a;->l:LT/I;

    .line 73
    .line 74
    new-instance v8, Lo/m;

    .line 75
    .line 76
    invoke-direct {v8}, Lo/m;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-static {v5}, Lo/C;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    iput-object v5, v8, Lo/m;->m:Ljava/lang/String;

    .line 84
    .line 85
    iput v1, v8, Lo/m;->n:I

    .line 86
    .line 87
    iput v2, v8, Lo/m;->B:I

    .line 88
    .line 89
    iput v6, v8, Lo/m;->C:I

    .line 90
    .line 91
    invoke-static {v8, v7}, LB/z;->p(Lo/m;LT/I;)V

    .line 92
    .line 93
    .line 94
    :cond_5
    iget v1, v0, LU/a;->f:I

    .line 95
    .line 96
    const/4 v5, 0x0

    .line 97
    const-wide/16 v6, 0x4e20

    .line 98
    .line 99
    const/4 v8, -0x1

    .line 100
    if-nez v1, :cond_b

    .line 101
    .line 102
    :try_start_0
    invoke-virtual/range {p0 .. p1}, LU/a;->b(LT/p;)I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    iput v1, v0, LU/a;->e:I
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    .line 108
    iput v1, v0, LU/a;->f:I

    .line 109
    .line 110
    iget v1, v0, LU/a;->g:I

    .line 111
    .line 112
    if-ne v1, v8, :cond_6

    .line 113
    .line 114
    invoke-interface/range {p1 .. p1}, LT/p;->getPosition()J

    .line 115
    .line 116
    .line 117
    iget v1, v0, LU/a;->e:I

    .line 118
    .line 119
    iput v1, v0, LU/a;->g:I

    .line 120
    .line 121
    :cond_6
    iget v1, v0, LU/a;->g:I

    .line 122
    .line 123
    iget v9, v0, LU/a;->e:I

    .line 124
    .line 125
    if-ne v1, v9, :cond_7

    .line 126
    .line 127
    iget v1, v0, LU/a;->h:I

    .line 128
    .line 129
    add-int/2addr v1, v2

    .line 130
    iput v1, v0, LU/a;->h:I

    .line 131
    .line 132
    :cond_7
    iget-object v1, v0, LU/a;->m:LT/C;

    .line 133
    .line 134
    instance-of v9, v1, LT/z;

    .line 135
    .line 136
    if-eqz v9, :cond_b

    .line 137
    .line 138
    check-cast v1, LT/z;

    .line 139
    .line 140
    iget-wide v9, v0, LU/a;->i:J

    .line 141
    .line 142
    iget-wide v11, v0, LU/a;->d:J

    .line 143
    .line 144
    add-long/2addr v9, v11

    .line 145
    add-long/2addr v9, v6

    .line 146
    invoke-interface/range {p1 .. p1}, LT/p;->getPosition()J

    .line 147
    .line 148
    .line 149
    move-result-wide v11

    .line 150
    iget v13, v0, LU/a;->e:I

    .line 151
    .line 152
    int-to-long v13, v13

    .line 153
    add-long/2addr v11, v13

    .line 154
    iget-object v13, v1, LT/z;->b:LE/B;

    .line 155
    .line 156
    iget v14, v13, LE/B;->j:I

    .line 157
    .line 158
    if-nez v14, :cond_8

    .line 159
    .line 160
    goto :goto_4

    .line 161
    :cond_8
    sub-int/2addr v14, v2

    .line 162
    invoke-virtual {v13, v14}, LE/B;->f(I)J

    .line 163
    .line 164
    .line 165
    move-result-wide v13

    .line 166
    sub-long v13, v9, v13

    .line 167
    .line 168
    const-wide/32 v15, 0x186a0

    .line 169
    .line 170
    .line 171
    cmp-long v13, v13, v15

    .line 172
    .line 173
    if-gez v13, :cond_9

    .line 174
    .line 175
    goto :goto_5

    .line 176
    :cond_9
    :goto_4
    iget-object v13, v1, LT/z;->a:LE/B;

    .line 177
    .line 178
    iget-object v1, v1, LT/z;->b:LE/B;

    .line 179
    .line 180
    iget v14, v1, LE/B;->j:I

    .line 181
    .line 182
    if-nez v14, :cond_a

    .line 183
    .line 184
    cmp-long v14, v9, v3

    .line 185
    .line 186
    if-lez v14, :cond_a

    .line 187
    .line 188
    invoke-virtual {v13, v3, v4}, LE/B;->b(J)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1, v3, v4}, LE/B;->b(J)V

    .line 192
    .line 193
    .line 194
    :cond_a
    invoke-virtual {v13, v11, v12}, LE/B;->b(J)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v9, v10}, LE/B;->b(J)V

    .line 198
    .line 199
    .line 200
    :goto_5
    iget-boolean v1, v0, LU/a;->n:Z

    .line 201
    .line 202
    if-eqz v1, :cond_b

    .line 203
    .line 204
    iget-wide v3, v0, LU/a;->o:J

    .line 205
    .line 206
    sub-long/2addr v3, v9

    .line 207
    invoke-static {v3, v4}, Ljava/lang/Math;->abs(J)J

    .line 208
    .line 209
    .line 210
    move-result-wide v3

    .line 211
    cmp-long v1, v3, v6

    .line 212
    .line 213
    if-gez v1, :cond_b

    .line 214
    .line 215
    iput-boolean v5, v0, LU/a;->n:Z

    .line 216
    .line 217
    iget-object v1, v0, LU/a;->k:LT/I;

    .line 218
    .line 219
    iput-object v1, v0, LU/a;->l:LT/I;

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :catch_0
    move-object/from16 v4, p1

    .line 223
    .line 224
    :goto_6
    move v5, v8

    .line 225
    goto :goto_8

    .line 226
    :cond_b
    :goto_7
    iget-object v1, v0, LU/a;->l:LT/I;

    .line 227
    .line 228
    iget v3, v0, LU/a;->f:I

    .line 229
    .line 230
    move-object/from16 v4, p1

    .line 231
    .line 232
    invoke-interface {v1, v4, v3, v2}, LT/I;->b(Lo/g;IZ)I

    .line 233
    .line 234
    .line 235
    move-result v1

    .line 236
    if-ne v1, v8, :cond_c

    .line 237
    .line 238
    goto :goto_6

    .line 239
    :cond_c
    iget v2, v0, LU/a;->f:I

    .line 240
    .line 241
    sub-int/2addr v2, v1

    .line 242
    iput v2, v0, LU/a;->f:I

    .line 243
    .line 244
    if-lez v2, :cond_d

    .line 245
    .line 246
    goto :goto_8

    .line 247
    :cond_d
    iget-object v9, v0, LU/a;->l:LT/I;

    .line 248
    .line 249
    iget-wide v1, v0, LU/a;->i:J

    .line 250
    .line 251
    iget-wide v10, v0, LU/a;->d:J

    .line 252
    .line 253
    add-long/2addr v10, v1

    .line 254
    iget v13, v0, LU/a;->e:I

    .line 255
    .line 256
    const/4 v14, 0x0

    .line 257
    const/4 v15, 0x0

    .line 258
    const/4 v12, 0x1

    .line 259
    invoke-interface/range {v9 .. v15}, LT/I;->d(JIIILT/H;)V

    .line 260
    .line 261
    .line 262
    iget-wide v1, v0, LU/a;->d:J

    .line 263
    .line 264
    add-long/2addr v1, v6

    .line 265
    iput-wide v1, v0, LU/a;->d:J

    .line 266
    .line 267
    :goto_8
    invoke-interface {v4}, LT/p;->getLength()J

    .line 268
    .line 269
    .line 270
    iget-object v1, v0, LU/a;->m:LT/C;

    .line 271
    .line 272
    if-eqz v1, :cond_e

    .line 273
    .line 274
    goto :goto_9

    .line 275
    :cond_e
    new-instance v1, LT/t;

    .line 276
    .line 277
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    invoke-direct {v1, v2, v3}, LT/t;-><init>(J)V

    .line 283
    .line 284
    .line 285
    iput-object v1, v0, LU/a;->m:LT/C;

    .line 286
    .line 287
    iget-object v2, v0, LU/a;->j:LT/q;

    .line 288
    .line 289
    invoke-interface {v2, v1}, LT/q;->s(LT/C;)V

    .line 290
    .line 291
    .line 292
    :goto_9
    if-ne v5, v8, :cond_f

    .line 293
    .line 294
    iget-object v1, v0, LU/a;->m:LT/C;

    .line 295
    .line 296
    instance-of v2, v1, LT/z;

    .line 297
    .line 298
    if-eqz v2, :cond_f

    .line 299
    .line 300
    iget-wide v2, v0, LU/a;->i:J

    .line 301
    .line 302
    iget-wide v6, v0, LU/a;->d:J

    .line 303
    .line 304
    add-long/2addr v2, v6

    .line 305
    move-object v4, v1

    .line 306
    check-cast v4, LT/z;

    .line 307
    .line 308
    iput-wide v2, v4, LT/z;->c:J

    .line 309
    .line 310
    iget-object v2, v0, LU/a;->j:LT/q;

    .line 311
    .line 312
    invoke-interface {v2, v1}, LT/q;->s(LT/C;)V

    .line 313
    .line 314
    .line 315
    :cond_f
    return v5
.end method

.method public final release()V
    .locals 0

    .line 1
    return-void
.end method
