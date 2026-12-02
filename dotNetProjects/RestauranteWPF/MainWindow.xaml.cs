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
        bool descuentoAplicado = false;
        public MainWindow()
        {
            InitializeComponent();
            abrirCocina(false);
            cocinaCerrada.IsChecked = true;
        }

        public void bocataClick(object sender, RoutedEventArgs e)
        {
            var selectedBocata = lomoQueso.IsChecked == true ? lomoQueso : tortilla.IsChecked == true ? tortilla : pechuga.IsChecked == true ? pechuga : null;
            totalBocata.Text = decimal.Parse(selectedBocata.Tag.ToString(), CultureInfo.InvariantCulture).ToString();
        }

        public void extrasClick(object sender, RoutedEventArgs e)
        { 
            var checkBox = (CheckBox)sender;
            if (checkBox.IsChecked == true)
            {
                totalBocata.Text = (decimal.Parse(totalBocata.Text) + decimal.Parse(checkBox.Tag.ToString(), CultureInfo.InvariantCulture)).ToString();
            }
            else
            {
                totalBocata.Text = (decimal.Parse(totalBocata.Text) - decimal.Parse(checkBox.Tag.ToString(), CultureInfo.InvariantCulture)).ToString();
            }
        }

        public void addClick(object sender, RoutedEventArgs e)
        {
            var selectedBocata = lomoQueso.IsChecked == true ? lomoQueso : tortilla.IsChecked == true ? tortilla : pechuga.IsChecked == true ? pechuga : null;
            if (cocinaAbierta.IsChecked == true && (selectedBocata != null))
            {
                btotalPedido += getTotalBocata(selectedBocata);
                totalPedido.Text = btotalPedido.ToString();
                addBocataTextBlock(selectedBocata);
                cleanForm(selectedBocata);
            }
            else
            {
                MessageBox.Show("La cocina está cerrada o no ha escogido ningún bocadillo.");
            }
        }

        public decimal getTotalBocata(RadioButton selectedBocata)
        {
            decimal bocata = decimal.Parse(selectedBocata.Tag.ToString(), CultureInfo.InvariantCulture);
            decimal extras = 0;
            foreach (var item in gridExtras.Children.OfType<DockPanel>())
            {
                CheckBox checkbox = item.Children.OfType<CheckBox>().FirstOrDefault();
                if (checkbox.IsChecked == true)
                {
                    extras += decimal.Parse(checkbox.Tag.ToString(), CultureInfo.InvariantCulture);
                }
            }

            return bocata + extras;
        }

        public void addBocataTextBlock(RadioButton selectedBocata)
        {
            string extras = getExtrasString();
            var dp = new StackPanel();
            panelPedido.Children.Add(dp);
            var tb = new TextBlock { Text = selectedBocata.Content.ToString(), Margin = new Thickness(10) };
            var tb2 = new TextBlock { Text = extras, Margin = new Thickness(20,5,0,0) };
            dp.Children.Add(tb);
            dp.Children.Add(tb2);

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

        public void abrirCocina(bool abrir)
        {
            foreach (var item in tipoBocata.Children.OfType<DockPanel>())
            {
                RadioButton radioButton = item.Children.OfType<RadioButton>().FirstOrDefault();
                radioButton.IsEnabled = abrir;
            }

            foreach (var item in gridExtras.Children.OfType<DockPanel>())
            {
                CheckBox checkbox = item.Children.OfType<CheckBox>().FirstOrDefault();
                checkbox.IsEnabled = abrir;
            }
        }

        public string getExtrasString()
        {
            string extras = "";
            foreach (var item in gridExtras.Children.OfType<DockPanel>())
            {
                CheckBox checkbox = item.Children.OfType<CheckBox>().FirstOrDefault();
                if (checkbox.IsChecked == true)
                {
                    extras += $"{checkbox.Content}\n";
                }
            }

            return extras;
        }

        public void abrirCocinaClick(object sender, RoutedEventArgs e)
        {
            abrirCocina(true);
        }

        public void cerrarCocinaClick(object sender, RoutedEventArgs e)
        {
            abrirCocina(false);
        }

        public void descuentoClick(object sender, RoutedEventArgs e)
        {

            if (discountPwd.Password == "1234" && !descuentoAplicado)
            {
                descuentoAplicado = true;
                totalPedido.Text = (double.Parse(totalPedido.Text) * 0.8).ToString();
                MessageBox.Show("Se ha aplicado un descuento del 20%");
            }
            else {
                discountPwd.Password = "";
                MessageBox.Show("Incorrecto, no se ha aplicado ningún descuento");
            }
        }
    }

}