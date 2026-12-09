

import java.awt.*;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.io.File;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class CustomStackQueuePalindrome{
 

    static class CharStack {
        private final char[] d;
        private int top = -1;

        CharStack(int cap) {
            d = new char[cap];
        }

        boolean isEmpty() {
            return top == -1;
        }

        void push(char c) {
            if (top < d.length - 1) {
                d[++top] = c;
            }
        }

        char pop() {
            if (isEmpty()) {
                throw new IllegalStateException("Empty");
            }
            return d[top--];
        }

        char[] snap() {
            char[] s = new char[top + 1];
            for (int i = 0; i <= top; i++) {
                s[i] = d[i];
            }
            return s;
        }
    }

    record Result(String raw, String cleaned, String reversed, int matched, boolean valid, boolean ok) {}

    static Result eval(String in) {
        if (in == null) {
            return new Result("", "", "", 0, false, false);
        }

        char[] b = new char[in.length()];
        int n = 0;
        for (int i = 0; i < in.length(); i++) {
            char c = Character.toLowerCase(in.charAt(i));
            if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) {
                b[n++] = c;
            }
        }

        if (n == 0) {
            return new Result(in, "", "", 0, false, false);
        }

        CharStack st = new CharStack(n);
        for (int i = 0; i < n; i++) {
            st.push(b[i]);
        }

        char[] rv = new char[n];
        int m = 0;
        boolean pal = true;
        for (int i = 0; i < n; i++) {
            rv[i] = st.pop();
            if (b[i] == rv[i]) {
                m++;
            } else {
                pal = false;
            }
        }

        return new Result(in, new String(b, 0, n), new String(rv), m, true, pal);
    }

    static class Ticker extends JPanel {
        private static final String TXT = "Created by Induru Udakara";
        private static final Color[] PAL = {
            new Color(56, 189, 248),
            new Color(168, 85, 247),
            new Color(52, 211, 153),
            new Color(251, 191, 36),
            new Color(251, 113, 133)
        };
        private double x = 14;
        private int dir = 1;
        private float ph = 0f;

        Ticker() {
            setPreferredSize(new Dimension(0, 40));
            setMinimumSize(new Dimension(0, 40));
            new Timer(22, e -> {
                ph += 0.11f;
                int w = getWidth();
                int tw = getFontMetrics(fnt()).stringWidth(TXT);
                if (w > tw + 24) {
                    x += dir * 1.5;
                    if (x + tw >= w - 12) {
                        x = w - 12 - tw;
                        dir = -1;
                    } else if (x <= 12) {
                        x = 12;
                        dir = 1;
                    }
                } else {
                    x = 12;
                }
                repaint();
            }).start();
        }

        private Font fnt() {
            float wave = 0.5f + 0.5f * (float) Math.sin(ph);
            int size = Math.round(12f + wave * 5f);
            return new Font("Segoe UI", Font.BOLD, size);
        }

        private Color col() {
            float p = (((ph * 0.08f) % 1f) + 1f) % 1f * PAL.length;
            int i1 = (int) p % PAL.length;
            int i2 = (i1 + 1) % PAL.length;
            float t = p - (int) p;
            Color a = PAL[i1];
            Color b = PAL[i2];
            int r = Math.round(a.getRed() + (b.getRed() - a.getRed()) * t);
            int g = Math.round(a.getGreen() + (b.getGreen() - a.getGreen()) * t);
            int bl = Math.round(a.getBlue() + (b.getBlue() - a.getBlue()) * t);
            return new Color(r, g, bl);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new GradientPaint(0, 0, new Color(15, 23, 42), getWidth(), 0, new Color(30, 27, 75)));
            g2.fillRect(0, 0, getWidth(), getHeight());

            Color c = col();
            Font f = fnt();
            g2.setFont(f);
            FontMetrics fm = g2.getFontMetrics();
            int pw = fm.stringWidth(TXT) + 18;
            int phH = Math.min(getHeight() - 6, fm.getHeight() + 6);
            int py = (getHeight() - phH) / 2;

            g2.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 45));
            g2.fillRoundRect((int) x - 9, py, pw, phH, 12, 12);

            g2.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 150));
            g2.drawRoundRect((int) x - 9, py, pw, phH, 12, 12);

            g2.setColor(c);
            g2.drawString(TXT, (int) x, py + ((phH - fm.getHeight()) / 2) + fm.getAscent());
            g2.dispose();
        }
    }

    static class SeuslLogo extends JPanel {
        private final Image logo;

        SeuslLogo() {
            setPreferredSize(new Dimension(78, 78));
            setMinimumSize(new Dimension(78, 78));
            setOpaque(false);
            Image found = null;
            for (String p : new String[]{"seusl_logo.png", "seusl.png", "src/seusl_logo.png"}) {
                File f = new File(p);
                if (f.exists() && f.isFile()) {
                    Image im = new ImageIcon(f.getAbsolutePath()).getImage();
                    if (im.getWidth(null) > 0) {
                        found = im;
                        break;
                    }
                }
            }
            logo = found;
        }

        private void applyCrispHints(Graphics2D g2) {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g2.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            applyCrispHints(g2);

            int size = Math.min(getWidth(), getHeight()) - 4;
            int ox = (getWidth() - size) / 2;
            int oy = (getHeight() - size) / 2;

            Shape badgeCircle = new Ellipse2D.Double(ox, oy, size, size);
            g2.setColor(Color.WHITE);
            g2.fill(badgeCircle);

            Graphics2D clipped = (Graphics2D) g2.create();
            applyCrispHints(clipped);
            clipped.clip(badgeCircle);

            if (logo != null) {
                int pad = 5;
                clipped.drawImage(logo, ox + pad, oy + pad, size - pad * 2, size - pad * 2, this);
            } else {
                drawCrispEmblem(clipped, ox, oy, size);
            }
            clipped.dispose();

            g2.setColor(new Color(250, 204, 21));
            g2.setStroke(new BasicStroke(2.2f));
            g2.draw(badgeCircle);
            g2.dispose();
        }

        private void drawCrispEmblem(Graphics2D g2, int ox, int oy, int size) {
            int cx = ox + size / 2;
            int cy = oy + size / 2 + 4;
            int rOuter = size / 2 - 12;

            g2.setColor(new Color(20, 20, 20));
            g2.setStroke(new BasicStroke(1.3f));

            int lionY = oy + 12;
            g2.drawOval(cx - 5, lionY - 5, 8, 7);
            g2.drawLine(cx - 6, lionY + 2, cx + 5, lionY + 2);
            g2.drawLine(cx - 5, lionY + 2, cx - 5, lionY + 7);
            g2.drawLine(cx + 4, lionY + 2, cx + 4, lionY + 7);
            g2.drawLine(cx - 6, lionY - 1, cx - 6, lionY - 7);

            g2.drawOval(cx - rOuter, cy - rOuter, rOuter * 2, rOuter * 2);
            g2.drawOval(cx - rOuter + 3, cy - rOuter + 3, (rOuter - 3) * 2, (rOuter - 3) * 2);
            g2.drawOval(cx - rOuter + 8, cy - rOuter + 8, (rOuter - 8) * 2, (rOuter - 8) * 2);

            for (int deg = 0; deg < 360; deg += 15) {
                double rad = Math.toRadians(deg);
                int bx = cx + (int) Math.round(Math.cos(rad) * (rOuter - 1.5));
                int by = cy + (int) Math.round(Math.sin(rad) * (rOuter - 1.5));
                g2.fillOval(bx - 1, by - 1, 2, 2);
            }

            for (int deg = -140; deg <= -40; deg += 20) {
                double rad = Math.toRadians(deg);
                int x1 = cx + (int) (Math.cos(rad) * 4);
                int y1 = cy + (int) (Math.sin(rad) * 4);
                int x2 = cx + (int) (Math.cos(rad) * (rOuter - 9));
                int y2 = cy + (int) (Math.sin(rad) * (rOuter - 9));
                g2.drawLine(x1, y1, x2, y2);
            }

            g2.setColor(Color.WHITE);
            g2.fillRect(cx - 11, cy - 6, 22, 12);
            g2.setColor(new Color(20, 20, 20));
            g2.setStroke(new BasicStroke(1.6f));
            g2.drawRect(cx - 11, cy - 6, 22, 12);
            g2.drawLine(cx, cy - 6, cx, cy + 6);

            g2.setStroke(new BasicStroke(1.2f));
            g2.draw(new Arc2D.Double(cx - 9, cy + 7, 18, 12, 0, 180, Arc2D.OPEN));
        }
    }

    static class Canvas extends JPanel {
        private char[] chs = new char[0];
        private String ph = "IDLE";
        private String det = "Waiting for input";
        private Color acc = new Color(99, 102, 241);
        private int foc = -1;
        private boolean cmp = false;
        private boolean cmpOk = true;
        private float pul = 0.5f;

        Canvas() {
            setPreferredSize(new Dimension(0, 134));
            setMinimumSize(new Dimension(0, 130));
            setBorder(BorderFactory.createLineBorder(new Color(99, 102, 241)));
        }

        void stack(char[] c, String p, String d, Color a) {
            chs = c == null ? new char[0] : c;
            ph = p;
            det = d;
            acc = a;
            foc = chs.length - 1;
            cmp = false;
            repaint();
        }

        void compare(String f, String r, int i, boolean ok) {
            chs = r == null ? new char[0] : r.toCharArray();
            ph = "COMPARING";
            acc = ok ? new Color(16, 185, 129) : new Color(244, 63, 94);
            det = "Index " + i + ": fwd '" + f.charAt(i) + "' vs rev '" + r.charAt(i) + "'";
            foc = i;
            cmp = true;
            cmpOk = ok;
            repaint();
        }

        void pulse(float v) {
            pul = v;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new GradientPaint(0, 0, new Color(15, 23, 42), getWidth(), getHeight(), new Color(23, 37, 64)));
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
            g2.setColor(acc);
            String hl = "STACK ENGINE  [" + ph + "]";
            g2.drawString(hl, 14, 19);

            g2.setFont(new Font("Consolas", Font.BOLD, 12));
            g2.setColor(new Color(226, 232, 240));
            g2.drawString(det, Math.max(195, g2.getFontMetrics().stringWidth(hl) + 30), 19);

            if (chs.length == 0) {
                g2.setFont(new Font("Consolas", Font.PLAIN, 13));
                g2.setColor(new Color(148, 163, 184));
                g2.drawString("[ Stack Buffer Empty — Type text or pick a sample to animate ]", 14, 72);
                g2.dispose();
                return;
            }

            int box = 38;
            int gap = 9;
            int vis = Math.max(1, (getWidth() - 32) / (box + gap));
            int st = Math.max(0, chs.length - vis);
            int x = 14;
            int y = 29;

            Font cf = new Font("Consolas", Font.BOLD, 16);
            g2.setFont(cf);
            FontMetrics fm = g2.getFontMetrics();

            for (int i = st; i < chs.length; i++) {
                boolean hi = i == foc;
                if (hi) {
                    g2.setColor(new Color(acc.getRed(), acc.getGreen(), acc.getBlue(), (int) (pul * 155)));
                    g2.fillRoundRect(x - 3, y - 3, box + 6, box + 6, 12, 12);
                }

                g2.setColor(hi ? acc : new Color(51, 65, 85));
                g2.fillRoundRect(x, y, box, box, 9, 9);

                g2.setStroke(new BasicStroke(hi ? 2.4f : 1.2f));
                g2.setColor(hi ? Color.WHITE : new Color(148, 163, 184));
                g2.drawRoundRect(x, y, box, box, 9, 9);

                String s = String.valueOf(chs[i]);
                g2.setColor(Color.WHITE);
                g2.drawString(s, x + (box - fm.stringWidth(s)) / 2, y + ((box - fm.getHeight()) / 2) + fm.getAscent());

                g2.setFont(new Font("Segoe UI", Font.BOLD, 10));
                int ly = y + box + 15;
                if (cmp && hi) {
                    String tg = cmpOk ? "OK" : "ERR";
                    g2.setColor(cmpOk ? new Color(110, 231, 183) : new Color(252, 165, 165));
                    g2.drawString(tg, x + (box - g2.getFontMetrics().stringWidth(tg)) / 2, ly);
                } else if (!cmp && i == chs.length - 1) {
                    g2.setColor(new Color(253, 224, 71));
                    g2.drawString("TOP", x + (box - g2.getFontMetrics().stringWidth("TOP")) / 2, ly);
                }

                g2.setFont(cf);
                x += box + gap;
            }
            g2.dispose();
        }
    }

    static class PalindromeFrame extends JFrame {
        private static final Color BG = new Color(15, 23, 42);
        private static final Color PANEL = new Color(30, 41, 59);
        private static final Color FIELD = new Color(15, 23, 42);
        private static final Color BORDER = new Color(71, 85, 105);
        private static final Color LIGHT = new Color(248, 250, 252);
        private static final Color SOFT = new Color(148, 163, 184);
        private static final Color INDIGO = new Color(99, 102, 241);
        private static final Color CYAN = new Color(6, 182, 212);
        private static final Color GOLD = new Color(250, 204, 21);
        private static final Color NEUTRAL = new Color(51, 65, 85);

        private static final Color OK_BG = new Color(6, 78, 59);
        private static final Color OK_FG = new Color(110, 231, 183);
        private static final Color OK_ROW = new Color(12, 48, 42);
        private static final Color OK_PILL = new Color(16, 185, 129);

        private static final Color ERR_BG = new Color(127, 29, 29);
        private static final Color ERR_FG = new Color(252, 165, 165);
        private static final Color ERR_ROW = new Color(56, 20, 28);
        private static final Color ERR_PILL = new Color(244, 63, 94);

        private final JTextField in = fld(true, true);
        private final JTextField cl = fld(false, false);
        private final JTextField rv = fld(false, false);
        private final JLabel badge = lbl("READY TO CHECK", 14, true);
        private final JLabel desc = lbl("Enter a word or sentence and watch the custom LIFO stack animate.", 12, false);
        private final JLabel sLen = pill("Chars: 0");
        private final JLabel sOps = pill("Stack Ops: 0");
        private final JLabel sMatch = pill("Matched: 0/0");
        private final JProgressBar bar = new JProgressBar(0, 100);
        private final Canvas cvs = new Canvas();
        private final DefaultListModel<String> hist = new DefaultListModel<>();
        private final JButton runBtn = btn("Run Animated Check", INDIGO, Color.WHITE, true);
        private final JComboBox<String> spd = new JComboBox<>(new String[]{"Normal", "Slow", "Fast"});
        private Timer timer;

        PalindromeFrame() {
            setTitle("Palindrome Checker — SEUSL Custom Stack Studio");
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setSize(840, 895);
            setMinimumSize(new Dimension(800, 865));
            setLocationRelativeTo(null);

            JPanel wrap = new JPanel(new BorderLayout());
            JPanel root = new JPanel(new BorderLayout(0, 12));
            wrap.setBackground(BG);
            root.setBackground(BG);
            root.setBorder(new EmptyBorder(14, 22, 18, 22));

            wrap.add(new Ticker(), BorderLayout.NORTH);
            root.add(header(), BorderLayout.NORTH);
            root.add(body(), BorderLayout.CENTER);
            root.add(history(), BorderLayout.SOUTH);
            wrap.add(root, BorderLayout.CENTER);
            setContentPane(wrap);

            final float[] p = {0f};
            new Timer(45, e -> cvs.pulse(0.5f + 0.35f * (float) Math.sin(p[0] += 0.14f))).start();
        }

        private JPanel header() {
            JPanel h = pnl(new BorderLayout(), INDIGO, 12, 16);
            JPanel centerBlock = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
            JPanel titles = new JPanel(new GridLayout(2, 1, 0, 3));
            centerBlock.setOpaque(false);
            titles.setOpaque(false);

            JLabel t = new JLabel("IUW PALINDROME STUDIO", SwingConstants.CENTER);
            JLabel s = new JLabel("South Eastern University of Sri Lanka  ", SwingConstants.CENTER);

            t.setFont(new Font("Segoe UI", Font.BOLD, 21));
            t.setForeground(LIGHT);
            s.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            s.setForeground(GOLD);

            titles.add(t);
            titles.add(s);
            centerBlock.add(new SeuslLogo());
            centerBlock.add(titles);
            h.add(centerBlock, BorderLayout.CENTER);
            return h;
        }

        private JPanel body() {
            JPanel c = pnl(new GridBagLayout(), BORDER, 14, 16);
            GridBagConstraints g = new GridBagConstraints();
            g.fill = GridBagConstraints.HORIZONTAL;
            g.weightx = 1;
            g.gridx = 0;

            g.gridy = 0;
            g.insets = new Insets(0, 0, 4, 0);
            c.add(cap("INPUT WORD OR SENTENCE"), g);

            g.gridy = 1;
            g.insets = new Insets(0, 0, 8, 0);
            c.add(in, g);

            g.gridy = 2;
            g.insets = new Insets(0, 0, 10, 0);
            c.add(samples(), g);

            g.gridy = 3;
            g.insets = new Insets(0, 0, 12, 0);
            c.add(controls(), g);

            g.gridy = 4;
            g.weighty = 0.25;
            g.insets = new Insets(2, 0, 10, 0);
            c.add(cvs, g);
            g.weighty = 0;

            bar.setStringPainted(true);
            bar.setPreferredSize(new Dimension(0, 22));
            bar.setForeground(CYAN);
            bar.setBackground(FIELD);
            bar.setBorder(BorderFactory.createLineBorder(BORDER));
            g.gridy = 5;
            g.insets = new Insets(0, 0, 12, 0);
            c.add(bar, g);

            JPanel out = new JPanel(new GridLayout(1, 2, 12, 0));
            JPanel l = new JPanel(new BorderLayout(0, 4));
            JPanel r = new JPanel(new BorderLayout(0, 4));
            out.setOpaque(false);
            l.setOpaque(false);
            r.setOpaque(false);
            l.add(cap("NORMALIZED TEXT"), BorderLayout.NORTH);
            l.add(cl);
            r.add(cap("REVERSED TEXT (LIFO POP)"), BorderLayout.NORTH);
            r.add(rv);
            out.add(l);
            out.add(r);
            g.gridy = 6;
            g.insets = new Insets(0, 0, 12, 0);
            c.add(out, g);

            JPanel st = new JPanel(new GridLayout(1, 3, 10, 0));
            st.setOpaque(false);
            st.add(sLen);
            st.add(sOps);
            st.add(sMatch);
            g.gridy = 7;
            g.insets = new Insets(0, 0, 10, 0);
            c.add(st, g);

            JPanel v = new JPanel(new BorderLayout(0, 4));
            v.setOpaque(false);
            badge.setOpaque(true);
            badge.setBackground(NEUTRAL);
            badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(8, 12, 8, 12)
            ));
            v.add(badge, BorderLayout.NORTH);
            v.add(desc, BorderLayout.SOUTH);
            g.gridy = 8;
            g.insets = new Insets(0, 0, 0, 0);
            c.add(v, g);
            return c;
        }

        private JPanel samples() {
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
            row.setOpaque(false);
            JLabel l = new JLabel("Quick Try:");
            l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            l.setForeground(SOFT);
            row.add(l);

            String[][] items = {
                {"LEVEL", "LEVEL"},
                {"racecar", "racecar"},
                {" ICT ", " ICT "},
                {"INDURU", "INDURU"}
            };
            for (String[] it : items) {
                JButton b = btn(it[1], NEUTRAL, CYAN, false);
                b.setBorder(new EmptyBorder(4, 10, 4, 10));
                b.addActionListener(e -> {
                    in.setText(it[0]);
                    animate();
                });
                row.add(b);
            }
            return row;
        }

        private JPanel controls() {
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
            row.setOpaque(false);

            JButton clr = btn("Clear", NEUTRAL, LIGHT, false);
            clr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(7, 15, 7, 15)
            ));

            JLabel sp = new JLabel("Speed:");
            sp.setFont(new Font("Segoe UI", Font.BOLD, 12));
            sp.setForeground(SOFT);

            spd.setFont(new Font("Segoe UI", Font.BOLD, 12));
            spd.setBackground(FIELD);
            spd.setForeground(LIGHT);

            runBtn.addActionListener(e -> animate());
            in.addActionListener(e -> animate());
            clr.addActionListener(e -> reset());

            row.add(runBtn);
            row.add(clr);
            row.add(sp);
            row.add(spd);
            return row;
        }

        private JPanel history() {
            JPanel p = pnl(new BorderLayout(0, 8), BORDER, 10, 14);
            JPanel top = new JPanel(new BorderLayout());
            p.setPreferredSize(new Dimension(0, 138));
            top.setOpaque(false);
            top.add(cap("EVALUATION HISTORY  (GREEN = PALINDROME  |  RED = NOT PALINDROME)"), BorderLayout.WEST);

            JButton clrLog = btn("Clear Log", FIELD, SOFT, false);
            clrLog.setFont(new Font("Segoe UI", Font.BOLD, 10));
            clrLog.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(3, 8, 3, 8)
            ));
            clrLog.addActionListener(e -> hist.clear());
            top.add(clrLog, BorderLayout.EAST);
            p.add(top, BorderLayout.NORTH);

            JList<String> list = new JList<>(hist);
            list.setBackground(FIELD);
            list.setFixedCellHeight(30);
            list.setCellRenderer((l, val, idx, sel, foc) -> {
                boolean ok = val != null && val.contains("[PALINDROME]");
                Color acc = ok ? OK_FG : ERR_FG;

                JPanel r = new JPanel(new BorderLayout(10, 0));
                r.setBackground(sel ? NEUTRAL : (ok ? OK_ROW : ERR_ROW));
                r.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 4, 2, 0, acc),
                    new EmptyBorder(4, 10, 4, 10)
                ));

                JLabel id = new JLabel("#" + (hist.size() - idx));
                JLabel tx = new JLabel(val);
                JLabel pl = new JLabel(ok ? "PALINDROME" : "NOT PALINDROME", SwingConstants.CENTER);

                id.setFont(new Font("Consolas", Font.BOLD, 11));
                id.setForeground(acc);
                tx.setFont(new Font("Consolas", Font.BOLD, 12));
                tx.setForeground(LIGHT);
                pl.setFont(new Font("Segoe UI", Font.BOLD, 10));
                pl.setForeground(Color.WHITE);
                pl.setBackground(ok ? OK_PILL : ERR_PILL);
                pl.setOpaque(true);
                pl.setBorder(new EmptyBorder(2, 8, 2, 8));

                r.add(id, BorderLayout.WEST);
                r.add(tx, BorderLayout.CENTER);
                r.add(pl, BorderLayout.EAST);
                return r;
            });

            JScrollPane sp = new JScrollPane(list);
            sp.setBorder(BorderFactory.createLineBorder(BORDER));
            sp.getViewport().setBackground(FIELD);
            p.add(sp, BorderLayout.CENTER);
            return p;
        }

        private void animate() {
            if (timer != null && timer.isRunning()) {
                timer.stop();
            }

            Result r = eval(in.getText());
            if (!r.valid()) {
                cl.setText("");
                rv.setText("");
                bar.setValue(0);
                sLen.setText("Chars: 0");
                sOps.setText("Stack Ops: 0");
                sMatch.setText("Matched: 0/0");
                cvs.stack(new char[0], "INVALID", "No letters or digits found", ERR_FG);
                verdict("INVALID OR EMPTY INPUT", "Please enter at least one letter or digit.", ERR_BG, ERR_FG);
                return;
            }

            String c = r.cleaned();
            String v = r.reversed();
            int n = c.length();
            int dly = "Slow".equals(spd.getSelectedItem()) ? 140
                    : "Fast".equals(spd.getSelectedItem()) ? 25 : 65;

            CharStack st = new CharStack(n);
            char[] pop = new char[n];

            cl.setText(c);
            rv.setText("");
            bar.setValue(0);
            sLen.setText("Chars: " + n);
            sOps.setText("Push/Pop: 0/0");
            sMatch.setText("Matched: 0/" + n);
            verdict("ANIMATING PIPELINE...", "Step 1: Push  ->  Step 2: Pop (Reverse)  ->  Step 3: Compare", NEUTRAL, CYAN);
            runBtn.setEnabled(false);

            final int[] step = {0};
            final int[] pIdx = {0};

            timer = new Timer(dly, e -> {
                if (step[0] < n) {
                    char ch = c.charAt(step[0]);
                    st.push(ch);
                    cvs.stack(st.snap(), "PUSH", "Pushed '" + ch + "' (" + (step[0] + 1) + "/" + n + ")", INDIGO);
                    sOps.setText("Push/Pop: " + (step[0] + 1) + "/0");
                } else if (step[0] < n * 2) {
                    char ch = st.pop();
                    pop[pIdx[0]++] = ch;
                    rv.setText(new String(pop, 0, pIdx[0]));
                    cvs.stack(st.snap(), "POP", "Popped '" + ch + "' (" + pIdx[0] + "/" + n + ")", CYAN);
                    sOps.setText("Push/Pop: " + n + "/" + pIdx[0]);
                } else if (step[0] < n * 3) {
                    int i = step[0] - n * 2;
                    cvs.compare(c, v, i, c.charAt(i) == v.charAt(i));
                } else {
                    timer.stop();
                    runBtn.setEnabled(true);
                    bar.setValue(100);
                    sMatch.setText("Matched: " + r.matched() + "/" + n);
                    boolean ok = r.ok();

                    cvs.stack(
                        v.toCharArray(),
                        ok ? "VERIFIED" : "MISMATCH",
                        ok ? "All " + n + " characters match" : r.matched() + "/" + n + " positions matched",
                        ok ? OK_FG : ERR_FG
                    );
                    verdict(
                        ok ? "PALINDROME VERIFIED" : "NOT A PALINDROME",
                        ok ? "Reversed stack output matches the normalized text." : "Reversed stack output differs from the normalized text.",
                        ok ? OK_BG : ERR_BG,
                        ok ? OK_FG : ERR_FG
                    );
                    hist.add(0, String.format("[%s] \"%s\" -> \"%s\"", ok ? "PALINDROME" : "NOT PALINDROME", r.raw(), v));
                    return;
                }

                step[0]++;
                int pct = Math.min(100, (step[0] * 100) / Math.max(1, n * 3));
                bar.setValue(pct);
            });

            timer.start();
        }

        private void reset() {
            if (timer != null && timer.isRunning()) {
                timer.stop();
            }
            runBtn.setEnabled(true);
            in.setText("");
            cl.setText("");
            rv.setText("");
            bar.setValue(0);
            sLen.setText("Chars: 0");
            sOps.setText("Stack Ops: 0");
            sMatch.setText("Matched: 0/0");
            cvs.stack(new char[0], "IDLE", "Waiting for input", INDIGO);
            verdict("READY TO CHECK", "Enter a word or sentence and watch the custom LIFO stack animate.", NEUTRAL, LIGHT);
            in.requestFocusInWindow();
        }

        private void verdict(String b, String d, Color bg, Color fg) {
            badge.setText(b);
            badge.setBackground(bg);
            badge.setForeground(fg);
            desc.setText(d);
        }

        private static JPanel pnl(LayoutManager lm, Color brd, int v, int h) {
            JPanel p = new JPanel(lm);
            p.setBackground(PANEL);
            p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(brd),
                new EmptyBorder(v, h, v, h)
            ));
            return p;
        }

        private static JLabel cap(String t) {
            JLabel l = new JLabel(t);
            l.setFont(new Font("Segoe UI", Font.BOLD, 11));
            l.setForeground(SOFT);
            return l;
        }

        private static JLabel lbl(String t, int sz, boolean b) {
            JLabel l = new JLabel(t, SwingConstants.CENTER);
            l.setFont(new Font("Segoe UI", b ? Font.BOLD : Font.PLAIN, sz));
            l.setForeground(b ? LIGHT : SOFT);
            return l;
        }

        private static JLabel pill(String t) {
            JLabel l = new JLabel(t, SwingConstants.CENTER);
            l.setFont(new Font("Segoe UI", Font.BOLD, 12));
            l.setForeground(LIGHT);
            l.setBackground(FIELD);
            l.setOpaque(true);
            l.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                new EmptyBorder(6, 8, 6, 8)
            ));
            return l;
        }

        private static JTextField fld(boolean edit, boolean bold) {
            JTextField f = new JTextField();
            f.setEditable(edit);
            f.setFont(new Font("Segoe UI", bold ? Font.BOLD : Font.PLAIN, bold ? 14 : 13));
            f.setForeground(LIGHT);
            f.setCaretColor(CYAN);
            f.setBackground(edit ? PANEL : FIELD);
            f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(edit ? INDIGO : BORDER),
                new EmptyBorder(7, 10, 7, 10)
            ));
            return f;
        }

        private static JButton btn(String t, Color bg, Color fg, boolean primary) {
            JButton b = new JButton(t);
            b.setFont(new Font("Segoe UI", Font.BOLD, primary ? 13 : 11));
            b.setBackground(bg);
            b.setForeground(fg);
            b.setFocusPainted(false);
            b.setOpaque(true);
            b.setBorderPainted(!primary);
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            if (primary) {
                b.setBorder(new EmptyBorder(8, 18, 8, 18));
            }
            return b;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new PalindromeFrame().setVisible(true));
    }
}