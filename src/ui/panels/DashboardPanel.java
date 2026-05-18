package ui.panels;

import net.miginfocom.swing.MigLayout;
import service.DashboardService;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private DashboardService dashboardService;

    private JLabel lblComposer;
    private JLabel lblRoyalty;
    private JLabel lblPending;
    private JLabel lblAsset;

    public DashboardPanel() {

        dashboardService = new DashboardService();

        initUI();

        loadDashboard();
    }

    // =====================================================
    // INIT UI
    // =====================================================
    private void initUI() {

        setBackground(new Color(18, 18, 18));

        setLayout(new BorderLayout());

        // =====================================================
        // MAIN CONTENT
        // =====================================================
        JPanel content = new JPanel();

        content.setOpaque(false);

        content.setBorder(
                BorderFactory.createEmptyBorder(
                        25,
                        25,
                        25,
                        25
                )
        );

        content.setLayout(new MigLayout(
                "wrap 4, fillx, insets 0, gap 15",
                "[grow][grow][grow][grow]",
                "[]25[]"
        ));

        // =====================================================
        // HEADER
        // =====================================================
        JPanel headerPanel = createHeaderPanel();

        content.add(
                headerPanel,
                "span 4, growx"
        );

        // =====================================================
        // LABEL VALUE
        // =====================================================
        lblComposer = createValueLabel();
        lblRoyalty = createValueLabel();
        lblPending = createValueLabel();
        lblAsset = createValueLabel();

        // =====================================================
        // CARD
        // =====================================================
        content.add(
                createDashboardCard(
                        "Total Composer",
                        lblComposer,
                        "terdaftar saat ini"
                ),
                "growx, h 140"
        );

        content.add(
                createDashboardCard(
                        "Total Royalty (Bln ini)",
                        lblRoyalty,
                        "↑ 15% dari bulan lalu"
                ),
                "growx, h 140"
        );

        content.add(
                createDashboardCard(
                        "Pencairan Pending",
                        lblPending,
                        "menunggu diproses"
                ),
                "growx, h 140"
        );

        content.add(
                createDashboardCard(
                        "Total Asset Lagu",
                        lblAsset,
                        "lagu terdaftar"
                ),
                "growx, h 140"
        );

        // FIX: gunakan CENTER agar tidak ada ruang kosong atas
        add(content, BorderLayout.CENTER);
    }

    // =====================================================
    // HEADER PANEL
    // =====================================================
    private JPanel createHeaderPanel() {

        JPanel panel = new JPanel(
                new BorderLayout()
        );

        panel.setOpaque(false);

        // =====================================================
        // TITLE CONTAINER
        // =====================================================
        JPanel left = new JPanel();

        left.setOpaque(false);

        left.setLayout(
                new BoxLayout(
                        left,
                        BoxLayout.Y_AXIS
                )
        );

        // =====================================================
        // TITLE
        // =====================================================
        JLabel title = new JLabel(
                "Dashboard Monitoring Royalti"
        );

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        // =====================================================
        // SUBTITLE
        // =====================================================
        JLabel subtitle = new JLabel(
                "Perancangan Sistem Monitoring Royalti Pencipta Karya Lagu Berbasis Java"
        );

        subtitle.setForeground(
                new Color(170, 170, 170)
        );

        subtitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        // =====================================================
        // ADD COMPONENT
        // =====================================================
        left.add(title);

        left.add(
                Box.createVerticalStrut(5)
        );

        left.add(subtitle);

        panel.add(left, BorderLayout.WEST);

        return panel;
    }

    // =====================================================
    // VALUE LABEL
    // =====================================================
    private JLabel createValueLabel() {

        JLabel label = new JLabel("0");

        label.setForeground(Color.WHITE);

        label.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        34
                )
        );

        return label;
    }

    // =====================================================
    // CARD
    // =====================================================
    private JPanel createDashboardCard(
            String title,
            JLabel value,
            String footer
    ) {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BorderLayout(0, 10)
        );

        panel.setBackground(
                new Color(38, 38, 38)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        18,
                        18,
                        18,
                        18
                )
        );

        // ======================================
        // TITLE
        // ======================================
        JLabel lblTitle = new JLabel(title);

        lblTitle.setForeground(
                new Color(180, 180, 180)
        );

        lblTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        // ======================================
        // FOOTER
        // ======================================
        JLabel lblFooter = new JLabel(footer);

        lblFooter.setForeground(
                new Color(130, 130, 130)
        );

        lblFooter.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        // ======================================
        // CENTER PANEL
        // ======================================
        JPanel center = new JPanel();

        center.setOpaque(false);

        center.setLayout(
                new BoxLayout(
                        center,
                        BoxLayout.Y_AXIS
                )
        );

        center.add(value);

        panel.add(lblTitle, BorderLayout.NORTH);
        panel.add(center, BorderLayout.CENTER);
        panel.add(lblFooter, BorderLayout.SOUTH);

        return panel;
    }

    // =====================================================
    // LOAD DATA
    // =====================================================
    private void loadDashboard() {

        lblComposer.setText(
                String.valueOf(
                        dashboardService.getTotalComposer()
                )
        );

        lblRoyalty.setText(
                dashboardService.formatRupiah(
                        dashboardService.getTotalGrossRoyalty()
                )
        );

        lblPending.setText(
                String.valueOf(
                        dashboardService.getTotalPayout()
                )
        );

        lblAsset.setText(
                String.valueOf(
                        dashboardService.getTotalAsset()
                )
        );
    }
}