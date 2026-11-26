using System.Globalization;
using System.Text;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;

namespace RestauranteWPF
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {

        decimal btotalPedido = 0;
        public MainWindow()
        {
            InitializeComponent();
            
        }

        public void bocataClick(object sender, RoutedEventArgs e)
        {
            var selectedBocata = lomoQueso.IsChecked == true ? lomoQueso : tortilla.IsChecked == true ? tortilla : pechuga.IsChecked == true ? pechuga : null;
            totalBocata.Text = decimal.Parse(selectedBocata.Tag.ToString(), CultureInfo.InvariantCulture).ToString();
        }

        public void addClick(object sender, RoutedEventArgs e) 
        {
            var selectedBocata = lomoQueso.IsChecked == true ? lomoQueso : tortilla.IsChecked == true ? tortilla : pechuga.IsChecked == true ? pechuga : null;
            //Validaciones:
            if (cocinaAbierta.IsChecked == true && (selectedBocata != null))
            {
                //Sumar el precio.
                btotalPedido += getTotalBocata(selectedBocata);
                totalPedido.Text = btotalPedido.ToString();
                //Acumular datos del bocadillo en la columna de la derecha.
                addBocataTextBlock(selectedBocata);
                //Limpiar formulario.
                cleanForm(selectedBocata);
            }
            else 
            {
                MessageBox.Show("La cocina está cerrada o no ha escogido ningún bocadillo.");    
            }
        }

        public decimal getTotalBocata(RadioButton selectedBocata) 
        {
            decimal bocata = decimal.Parse(selectedBocata.Tag.ToString(),CultureInfo.InvariantCulture);
            decimal extras = 0;
            foreach (var item in gridExtras.Children.OfType<DockPanel>())
            {
                CheckBox checkbox = item.Children.OfType<CheckBox>().FirstOrDefault();
                if (checkbox.IsChecked == true)
                {
                    extras += decimal.Parse(checkbox.Tag.ToString(),CultureInfo.InvariantCulture);
                }
            }

            return bocata + extras;
        }

        public void addBocataTextBlock(RadioButton selectedBocata)
        {
            var dp = new DockPanel();
            panelPedido.Children.Add(dp);
            var tb = new TextBlock { Text = selectedBocata.Content.ToString(), Margin = new Thickness(10) };
            dp.Children.Add(tb);
        }

        public void cleanForm(RadioButton selectedBocata) 
        {
            selectedBocata.IsChecked = false;
            foreach (var item in gridExtras.Children.OfType<DockPanel>())
            {
                CheckBox checkbox = item.Children.OfType<CheckBox>().FirstOrDefault();
                if (checkbox.IsChecked == true)
                {
                    checkbox.IsChecked = false;
                }
            }

            totalBocata.Text = "0";
        }

    }
}