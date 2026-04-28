package ra.app.product.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "spacecrafts")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Spacecraft {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@NotBlank(message = "Tên không được để trống")
	@Size(min=5, max=100, message = "Tên phải có độ dài từ 5 đến 100 ký tự")
	@Column(name="name", nullable = false)
	private String name;
	@Column(name = "manufacturer", nullable = false)
	@NotBlank(message = "Nhà sản xuất không được để trống")
	private String manufacturer;
	@NotNull(message = "Ngày phóng không được để trống")
	@PastOrPresent(message = "Ngày phóng phải là ngày hiện tại hoặc trong quá khứ")
	@Column(name = "launch_date", nullable = false)
	private LocalDate launchDate;
}
